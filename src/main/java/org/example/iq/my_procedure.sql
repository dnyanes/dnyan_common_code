CREATE PROCEDURE MY_PROCEDURE
    @inputParam INT,                  -- input parameter
    @outputParam VARCHAR(200) OUTPUT  -- output parameter
AS
BEGIN
    SET NOCOUNT ON;

    BEGIN TRY
        -- Example logic: return a message based on input
        IF @inputParam > 0
            SET @outputParam = 'Valid input: ' + CAST(@inputParam AS VARCHAR(10));
        ELSE
            SET @outputParam = 'Invalid input';
    END TRY

    BEGIN CATCH
        -- Capture error details
        DECLARE @ErrorMessage NVARCHAR(4000);
        DECLARE @ErrorSeverity INT;
        DECLARE @ErrorState INT;

        SELECT
            @ErrorMessage = ERROR_MESSAGE(),
            @ErrorSeverity = ERROR_SEVERITY(),
            @ErrorState = ERROR_STATE();

        -- Return error message in output parameter
        SET @outputParam = 'Error occurred: ' + @ErrorMessage;

        -- Optionally rethrow the error if you want the caller to handle it
        -- RAISERROR(@ErrorMessage, @ErrorSeverity, @ErrorState);
    END CATCH
END;
GO
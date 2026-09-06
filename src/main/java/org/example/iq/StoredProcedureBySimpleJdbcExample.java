package org.example.iq;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;

import javax.sql.DataSource;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Map;

class StoredProcedureExample {

    private JdbcTemplate jdbcTemplate;

    public StoredProcedureExample(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String callMyProcedure(int inputParam) {


        return jdbcTemplate.execute(
                new CallableStatementCreator() {
                    @Override
                    public CallableStatement createCallableStatement(Connection con) throws SQLException {
                        CallableStatement cs = con.prepareCall("{call MY_PROCEDURE(?, ?)}");
                        cs.setInt(1, inputParam);          // input parameter
                        cs.registerOutParameter(2, Types.VARCHAR); // output parameter
                        return cs;
                    }
                },
                new CallableStatementCallback<String>() {
                    @Override
                    public String doInCallableStatement(CallableStatement cs) throws SQLException {
                        cs.execute();
                        return cs.getString(2); // return output parameter
                    }
                }
        );

    }

}



public class StoredProcedureBySimpleJdbcExample {

    private SimpleJdbcCall simpleJdbcCall;

    public StoredProcedureBySimpleJdbcExample(DataSource dataSource) {
        this.simpleJdbcCall = new SimpleJdbcCall(new JdbcTemplate(dataSource))
                .withProcedureName("MY_PROCEDURE");
    }

    public String callMyProcedure(int inputParam) {
        MapSqlParameterSource in = new MapSqlParameterSource()
                .addValue("inputParam", inputParam);

        Map<String, Object> out = simpleJdbcCall.execute(in);

        return (String) out.get("outputParam"); // assuming procedure returns outputParam
    }
}

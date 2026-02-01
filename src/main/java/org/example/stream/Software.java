package org.example.stream;

public class Software {

	String name;
	Integer version;

	public Software(String name, Integer version) {
		super();
		this.name = name;
		this.version = version;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

	@Override
	public String toString() {
		return "Software [name=" + name + ", version=" + version + "]";
	}
	
	
	
}

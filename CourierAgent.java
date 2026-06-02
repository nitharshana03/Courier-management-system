package com.wipro.cms.entity;

public class CourierAgent 
{
	private String agentid;
	private String name;
	private boolean active;
	
	public CourierAgent(String agentid,String name,boolean active)
	{
		this.agentid=agentid;
		this.name=name;
		this.active=active;
	}

	public String getAgentid() {
		return agentid;
	}

	public void setAgentid(String agentid) {
		this.agentid = agentid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}
	
}

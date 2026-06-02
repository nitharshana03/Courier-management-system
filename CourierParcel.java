package com.wipro.cms.entity;

public class CourierParcel 
{
	private String parcellid;
	private String sendername;
	private String receiverName;
	private String agentId;
	private String status;
	public CourierParcel(String parcellid, String sendername, String receiverName, String agentId, String status) {

		this.parcellid = parcellid;
		this.sendername = sendername;
		this.receiverName = receiverName;
		this.agentId = agentId;
		this.status = status;
	}
	public String getParcellid() {
		return parcellid;
	}
	public void setParcellid(String parcellid) {
		this.parcellid = parcellid;
	}
	public String getSendername() {
		return sendername;
	}
	public String getReceiverName() {
		return receiverName;
	}
	public String getAgentId() {
		return agentId;
	}
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
}

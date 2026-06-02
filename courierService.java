package com.wipro.cms.service;
import java.util.ArrayList;
import com.wipro.cms.entity.*;
import com.wipro.cms.util.*;

public class courierService 
{
	private ArrayList<CourierAgent> agents;
	private ArrayList<CourierParcel> parcels;
	private ArrayList<ParcelUpdate> updates;
	public courierService(ArrayList<CourierAgent> agents, ArrayList<CourierParcel> parcels, 
	ArrayList<ParcelUpdate> updates) 
	{
		this.agents=agents;
		this.parcels=parcels;
		this.updates=updates;
	}
	public CourierAgent findAgent(String agentId) throws AgentNotFoundException
	{
		for(CourierAgent agent : agents)
		{
			if(agent.getAgentid().equals(agentId))
				return agent;
		}
		throw new AgentNotFoundException("Agent not found");
	}
	public void bookParcel(CourierParcel parcel) 
	{
		parcel.setStatus("Booked");
		parcels.add(parcel);
		System.out.println("Parcel is booked");
	}
	public CourierParcel findParcel(String parcelId) throws ParcelNotFoundException
	{
		for(CourierParcel parcel : parcels)
		{
			if(parcel.getParcellid().equals(parcelId))
				return parcel;
		}
		throw new ParcelNotFoundException("Parcel not found");
	}
	public void assignParcelToAgent(String parcelId, String agentId) throws AgentNotFoundException, ParcelNotFoundException
	{
		CourierAgent agent=findAgent(agentId);
		CourierParcel parcel=findParcel(parcelId);
		
		parcel.setAgentId(agent.getAgentid());
		
		System.out.println("Parcel is assinged");
	}
	public void updateParcelStatus(String parcelId, String newStatus) throws ParcelNotFoundException
	{
		CourierParcel parcel=findParcel(parcelId);
		parcel.setStatus(newStatus);
		
		System.out.println("Status updated");
	}
	public void addParcelUpdate(String parcelId, String date, String notes) throws ParcelNotFoundException, ParcelOperationException 
	{
		findParcel(parcelId);
		if(notes==null || notes.trim().isEmpty())
		{
			throw new ParcelOperationException("Updates notes cannot be empty");
		}
		
		String updateId="U"+(updates.size()+1);
		
		ParcelUpdate update=new ParcelUpdate(updateId,parcelId,date,notes);
		
		updates.add(update);
		System.out.println("Parcel update added");
	}
	public ArrayList<ParcelUpdate> getParcelHistory(String parcelId) throws ParcelNotFoundException
	{
		findParcel(parcelId);
		ArrayList<ParcelUpdate> history=new ArrayList<>();
		for(ParcelUpdate update :updates)
		{
			if(update.getParcelId().equals(parcelId)) {
				history.add(update);
			}
		}
		return history;
	}
	public void cancelParcel(String parcelId) throws ParcelNotFoundException
	{
		CourierParcel parcel=findParcel(parcelId);
		
		parcels.remove(parcel);
		
		updates.removeIf(update->update.getParcelId().equals(parcelId));
		
		System.out.println("Parcel cancelled");
	}
	public void displayAgentParcels(String agentId)
	{
		for(CourierParcel parcel :parcels)
		{
			if(agentId.equals(parcel.getAgentId()))
			{
				System.out.println(parcel.getParcellid()+" "+parcel.getStatus());
			}
		}
	}
	
	public void displayAllParcels() 
	{
		for(CourierParcel parcel :parcels)
		{
			System.out.println("Parcel Id :"+parcel.getParcellid()+"\n "+"Sender :"+parcel.getSendername()+"\n "+"Recevier :"
					+parcel.getReceiverName()+"\n "+"Status :"+parcel.getStatus());
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

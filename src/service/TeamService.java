package service;

import java.util.Scanner;

import entity.Team;
import repository.TeamRepository;

public class TeamService { 
	
	public void printTeamDetails() {
		
		Team team = TeamRepository.getMITeamDetails();
		
		System.out.println(team.getId());
			
		System.out.println(team.getTeamName());
		System.out.println(team.getCaptainName());
		System.out.println(team.getCoachName());
		System.out.println(team.getnRR());
		System.out.println(team.isQualified());
		
		
	}
		
		
		public void selectOptions() { 
			Scanner sc = new Scanner(System.in);
			System.out.println("Welcome to IPL portal ");
			System.out.println("Please select following options - ");
			System.out.println("1. Get All Team Details");
			System.out.println("2. Get team details by short name");

			int input = sc.nextInt();
			System.err.println("You have selected option : " + input);

			switch (input) {
			//get All team details
			case 1: {
				System.out.println(TeamRepository.getMITeamDetails());
				System.out.println(TeamRepository.getRCBTeamDetails());
				System.out.println(TeamRepository.getMITeamDetails());
				System.out.println(TeamRepository.getRCBTeamDetails());
				System.out.println(TeamRepository.getMITeamDetails());
				System.out.println(TeamRepository.getRCBTeamDetails());
				System.out.println(TeamRepository.getMITeamDetails());
				System.out.println(TeamRepository.getRCBTeamDetails());
				System.out.println(TeamRepository.getMITeamDetails());
				System.out.println(TeamRepository.getRCBTeamDetails());
				// call all remaining 8 team methods here

				break;
			}
			//get team details by short Name
			case 2: {
				System.out.println("Please enter your fav team's short name : ");
				String teamShortName = sc.next(); 
				System.err.println("entered team short name is  : " + teamShortName);
				getTeamByShortName(teamShortName);
				break;
			}
			case 3 : {
				
				
				// for get team details by ID
				// further logic should not have switch case
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + input);
			}
		}

		private void getTeamByShortName(String shortName) {
			// here we will write a code logic to get team details by short name
			switch (shortName) {
			case "MI": {
				System.out.println(TeamRepository.getMITeamDetails());
				break;
			}
			case "RCB" : {
				System.out.println(TeamRepository.getRCBTeamDetails());
				break;
			}
			
			case "CSK" : {
				System.out.println(TeamRepository.getRCBTeamDetails());
				break;
			}
			
			case "KKR" : {
				System.out.println(TeamRepository.getRCBTeamDetails());
				break;
			}
			
			case "RR" : {
				System.out.println(TeamRepository.getRCBTeamDetails());
				break;
			}
			
			case "SHR" : {
				System.out.println(TeamRepository.getRCBTeamDetails());
				break;
			}
			
			case "LSG" : {
				System.out.println(TeamRepository.getRCBTeamDetails());
				break;
			}
			
			case "DC" : {
				System.out.println(TeamRepository.getRCBTeamDetails());
				break;
			}
			
			case "PBKS" : {
				System.out.println(TeamRepository.getRCBTeamDetails());
				break;
			}
			
			case "GT" : {
				System.out.println(TeamRepository.getRCBTeamDetails());
				break;
			}
			// add remaining teams cases here.
			default:
				throw new IllegalArgumentException("Unexpected value: " + shortName);
			}
		

			
		
		
	}

}

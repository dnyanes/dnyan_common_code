package org.example.dnyan.workspace;

import org.example.stream.Software;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class CalDemoApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Software> softwares = new ArrayList<>();
		softwares.add(new Software("WIN",10));
		softwares.add(new Software("WIN",8));
		softwares.add(new Software("CENTOS",6));
		softwares.add(new Software("CENTOS",7));
		
		Map<String, Software> latestSoftwares = softwares.stream()
				.collect(Collectors.groupingBy(software -> software.getName()
				,Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(soft -> soft.getVersion())), Optional::get)));
		
		latestSoftwares.forEach((os,version) -> System.out.println("latest OS :"+os+" version:"+version));
		
		
		int arr[] = {4,2,6,9,1};

        int [] sortedArray =  Arrays.stream(arr)
                .boxed()
                .sorted((a, b) -> b - a)
                .mapToInt(Integer::intValue)
                .toArray();

        System.out.println("sorted array =>"+Arrays.toString(sortedArray));

		int length = arr.length;
		
		for(int i=0;i<length-1;i++) {
			for(int j=0;j<length-i-1;j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
				
			}
		}
		
		Arrays.stream(arr).forEach(num -> System.out.print(num+" "));

		
	}

}

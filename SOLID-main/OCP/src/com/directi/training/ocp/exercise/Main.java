package com.directi.training.ocp.exercise;

public class Main {
	    public static void main(String[] args)
	    {
	        ResourceAllocator allocator = new ResourceAllocator();

	        int id1 = allocator.allocate("TIME_SLOT");
	        allocator.free("TIME_SLOT", id1);

	        int id2 = allocator.allocate("COMPUTE_SLOT");
	        allocator.free("COMPUTE_SLOT", id2);
	    }
	}

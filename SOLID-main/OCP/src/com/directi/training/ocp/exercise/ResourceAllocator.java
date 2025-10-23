package com.directi.training.ocp.exercise;

import java.util.HashMap;
import java.util.Map;

public class ResourceAllocator
{
    private static final int INVALID_RESOURCE_ID = -1;
    private final Map<String, Resource> resources = new HashMap<>();

    public ResourceAllocator()
    {
        resources.put("TIME_SLOT", new TimeSlotResource());
        resources.put("SPACE_SLOT", new SpaceSlotResource());
        resources.put("COMPUTE_SLOT", new ComputeSlotResource());
    }

    public int allocate(String resourceType)
    {
        Resource resource = resources.get(resourceType);
        if (resource == null) {
            System.out.println("ERROR: Invalid resource type");
            return INVALID_RESOURCE_ID;
        }
        return resource.allocate();
    }

    public void free(String resourceType, int resourceId)
    {
        Resource resource = resources.get(resourceType);
        if (resource == null) {
            System.out.println("ERROR: Invalid resource type");
            return;
        }
        resource.free(resourceId);
    }
}

package com.directi.training.ocp.exercise;

public class ComputeSlotResource implements Resource
{
    @Override
    public int allocate()
    {
        int resourceId = findFreeComputeSlot();
        markComputeSlotBusy(resourceId);
        return resourceId;
    }

    @Override
    public void free(int resourceId)
    {
        markComputeSlotFree(resourceId);
    }

    private int findFreeComputeSlot() { return 0; }
    private void markComputeSlotBusy(int id) {}
    private void markComputeSlotFree(int id) {}
}

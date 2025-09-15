package de.stiftkeppel.sumr;

class libFrameTimer
{
    private double frameTime;
    private double startTime;


    public libFrameTimer(double frameTime)
    {
        this.frameTime = frameTime;
    }

    public void setFrameTime(double frameTime)
    {
        this.frameTime = frameTime;
    }

    public void startFrame()
    {
        startTime = System.nanoTime();
    }

    public double waitFrame()
    {
        while (System.nanoTime() < startTime + frameTime) {
        }
        double waitedTime = System.nanoTime() - startTime;
        //System.out.println("waitedTime: " + waitedTime);
        startTime = System.nanoTime();
        return waitedTime;
    }
}

package com.JobFindingPlatform.DTO;

public class ApplicationStatusDTO {

    private int totalApplications;
    private int totalShortlisted;
    private int totalRejected;
    private int totalPending;

    public ApplicationStatusDTO() {}

    public ApplicationStatusDTO(int totalApplications, int totalShortlisted, int totalRejected, int totalPending) {
        this.totalApplications = totalApplications;
        this.totalShortlisted = totalShortlisted;
        this.totalRejected = totalRejected;
        this.totalPending = totalPending;
    }

    // Getters and Setters
    public int getTotalApplications() {
        return totalApplications;
    }

    public void setTotalApplications(int totalApplications) {
        this.totalApplications = totalApplications;
    }

    public int getTotalShortlisted() {
        return totalShortlisted;
    }

    public void setTotalShortlisted(int totalShortlisted) {
        this.totalShortlisted = totalShortlisted;
    }

    public int getTotalRejected() {
        return totalRejected;
    }

    public void setTotalRejected(int totalRejected) {
        this.totalRejected = totalRejected;
    }

    public int getTotalPending() {
        return totalPending;
    }

    public void setTotalPending(int totalPending) {
        this.totalPending = totalPending;
    }
}


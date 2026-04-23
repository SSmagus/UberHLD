package com.rideshare.ride_service.model;


import org.aspectj.weaver.tools.MatchingContext;

/*
* FLOW:
* REQUEST -> MATCHING -> ACCEPTED -> DRIVER_ARRIVING
*         -> Ride_started -> Completed
*         -> cancelled
* */
public enum RideStatus {
    REQUESTED,
    MATCHING,
    ACCEPTED,
    DRIVER_ARRIVING,
    RIDE_STARTED,
    COMPLETED,
    CANCELLED
}

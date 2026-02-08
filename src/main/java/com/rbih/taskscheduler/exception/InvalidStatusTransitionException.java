package com.rbih.taskscheduler.exception;

import com.rbih.taskscheduler.model.Status;

public class InvalidStatusTransitionException extends RuntimeException {
    public InvalidStatusTransitionException(Status oldStatus, Status newStatus)
    {
        super("Cannot transition from "+ oldStatus + "to" + newStatus);
    }
}

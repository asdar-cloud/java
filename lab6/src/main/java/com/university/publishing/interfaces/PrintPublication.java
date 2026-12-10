package com.university.publishing.interfaces;

import com.university.publishing.model.PublicationStatus;

public interface PrintPublication extends Contractable, Editable, Printable, Payable, LifecycleManageable {
    String getTitle();
    PublicationStatus getStatus();
}

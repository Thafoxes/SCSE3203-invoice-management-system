package com.special_topics_group_six.nudgewise.dto;

import com.special_topics_group_six.nudgewise.model.BusinessProfile;
import com.special_topics_group_six.nudgewise.model.Customer;

public class PartyDetailsDTO {
    private Customer buyer;
    private BusinessProfile seller;

    public PartyDetailsDTO() {
    }

    public Customer getBuyer() { return buyer; }
    public void setBuyer(Customer buyer) { this.buyer = buyer; }
    public BusinessProfile getSeller() { return seller; }
    public void setSeller(BusinessProfile seller) { this.seller = seller; }
}

package com.special_topics_group_six.nudgewise.dto;

import com.special_topics_group_six.nudgewise.model.BusinessProfile;
import com.special_topics_group_six.nudgewise.model.Customer;
import com.special_topics_group_six.nudgewise.model.Invoice;
import com.special_topics_group_six.nudgewise.model.InvoiceItem;
import com.special_topics_group_six.nudgewise.model.Policy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InvoiceDraftDTO {
    private Invoice invoice;
    private BusinessProfile seller;
    private Customer buyer;
    private Policy policy;
    private List<InvoiceItem> lineItems = new ArrayList<InvoiceItem>();
    private Map<String, BigDecimal> taxSummary = new LinkedHashMap<String, BigDecimal>();

    public InvoiceDraftDTO() {
    }

    public Invoice getInvoice() { return invoice; }
    public void setInvoice(Invoice invoice) { this.invoice = invoice; }
    public BusinessProfile getSeller() { return seller; }
    public void setSeller(BusinessProfile seller) { this.seller = seller; }
    public Customer getBuyer() { return buyer; }
    public void setBuyer(Customer buyer) { this.buyer = buyer; }
    public Policy getPolicy() { return policy; }
    public void setPolicy(Policy policy) { this.policy = policy; }
    public List<InvoiceItem> getLineItems() { return lineItems; }
    public void setLineItems(List<InvoiceItem> lineItems) { this.lineItems = lineItems; }
    public Map<String, BigDecimal> getTaxSummary() { return taxSummary; }
    public void setTaxSummary(Map<String, BigDecimal> taxSummary) { this.taxSummary = taxSummary; }
}

package com.special_topics_group_six.nudgewise.dto;

import com.special_topics_group_six.nudgewise.model.Policy;
import com.special_topics_group_six.nudgewise.model.TaxPolicy;

import java.util.ArrayList;
import java.util.List;

public class PolicyBundleDTO {
    private List<TaxPolicy> taxPolicies = new ArrayList<TaxPolicy>();
    private Policy activePolicy;

    public PolicyBundleDTO() {
    }

    public List<TaxPolicy> getTaxPolicies() { return taxPolicies; }
    public void setTaxPolicies(List<TaxPolicy> taxPolicies) { this.taxPolicies = taxPolicies; }
    public Policy getActivePolicy() { return activePolicy; }
    public void setActivePolicy(Policy activePolicy) { this.activePolicy = activePolicy; }
}

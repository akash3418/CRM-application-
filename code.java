package javaprograms;

import java.util.*;


class User {
    private int id;
    private String name;
    private String role;
    private String email;
    private String phone;

    public User(int id, String name, String role, String email, String phone) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.email = email;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getRole() { return role; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String toString() {
        return "User: " + name + " (" + role + "), Email: " + email;
    }
}


class SalesManager extends User {
    private boolean approvalRights;

    public SalesManager(int id, String name, String email, String phone) {
        super(id, name, "Sales Manager", email, phone);
        this.approvalRights = true;
    }

    public boolean hasApprovalRights() { return approvalRights; }

    @Override
    public String toString() {
        return super.toString() + " [Manager privileges]";
    }
}


class Lead {
    private int leadId;
    private String company;
    private String contactPerson;
    private String status;
    private int score;
    private String phone;

    public Lead(int leadId, String company, String contactPerson, String status, int score, String phone) {
        this.leadId = leadId;
        this.company = company;
        this.contactPerson = contactPerson;
        this.status = status;
        this.score = score;
        this.phone = phone;
    }

    public int getLeadId() { return leadId; }
    public String getCompany() { return company; }
    public String getContactPerson() { return contactPerson; }
    public String getStatus() { return status; }
    public int getScore() { return score; }
    public String getPhone() { return phone; }
    public void setStatus(String status) { this.status = status; }
    public void setScore(int score) { this.score = score; }

    @Override
    public String toString() {
        return "Lead #" + leadId + ": " + company + ", Contact: " + contactPerson + " [" + status + "] Score: " + score;
    }
}


class Customer {
    private int customerId;
    private String company;
    private String primaryContact;
    private String phone;
    private ArrayList<String> contracts;

    public Customer(int customerId, String company, String primaryContact, String phone) {
        this.customerId = customerId;
        this.company = company;
        this.primaryContact = primaryContact;
        this.phone = phone;
        this.contracts = new ArrayList<>();
    }

    public int getCustomerId() { return customerId; }
    public String getCompany() { return company; }
    public String getPrimaryContact() { return primaryContact; }
    public String getPhone() { return phone; }
    public ArrayList<String> getContracts() { return contracts; }
    public void addContract(String contract) { contracts.add(contract); }

    @Override
    public String toString() {
        return "Customer: " + company + ", Contact: " + primaryContact + ", Contracts: " + contracts.size();
    }
}


class CRMManager {
    private HashMap<Integer, User> users = new HashMap<>();
    private HashMap<Integer, Lead> leads = new HashMap<>();
    private HashMap<Integer, Customer> customers = new HashMap<>();

    public void addUser(User user) {
        users.put(user.getId(), user);
        System.out.println("User added: " + user.getName());
    }

    public void addLead(Lead lead) {
        leads.put(lead.getLeadId(), lead);
        System.out.println("Lead added: " + lead);
    }

    public void convertLead(int leadId) {
        Lead lead = leads.get(leadId);
        if (lead != null) {
            Customer customer = new Customer(leadId, lead.getCompany(), lead.getContactPerson(), lead.getPhone());
            customers.put(customer.getCustomerId(), customer);
            leads.remove(leadId);
            System.out.println("Lead #" + leadId + " converted to Customer: " + customer);
        } else {
            System.out.println("Lead not found.");
        }
    }

    
    public Lead search(String company) {
        for (Lead l : leads.values())
            if (l.getCompany().equalsIgnoreCase(company)) return l;
        return null;
    }

    public Lead searchByPerson(String contactPerson) {
        for (Lead l : leads.values())
            if (l.getContactPerson().equalsIgnoreCase(contactPerson)) return l;
        return null;
    }

    public Lead searchByPhone(String phone) {
        for (Lead l : leads.values())
            if (l.getPhone().equals(phone)) return l;
        return null;
    }

    public List<Lead> listLeadsByStatus(String status) {
        ArrayList<Lead> result = new ArrayList<>();
        for (Lead l : leads.values())
            if (l.getStatus().equalsIgnoreCase(status)) result.add(l);
        return result;
    }

    public List<Lead> listLeadsByScore(int minScore) {
        ArrayList<Lead> result = new ArrayList<>();
        for (Lead l : leads.values())
            if (l.getScore() >= minScore) result.add(l);
        return result;
    }

    public int conversionsThisWeek() {
        return customers.size();
    }

    public void showUsers() {
        for (User u : users.values()) {
            System.out.println(u);  // Polymorphic toString()
        }
    }
}


public class CRMAppMain {
    public static void main(String[] args) {
        CRMManager manager = new CRMManager();

        
        User emp = new User(1, "Asha", "Sales Executive", "asha@crm.com", "9990001111");
        SalesManager mgr = new SalesManager(2, "Rahul", "rahul@crm.com", "8881112222");
        manager.addUser(emp);
        manager.addUser(mgr);

       
        manager.addLead(new Lead(101, "InfyTech", "Priya", "New", 75, "9988776655"));
        manager.addLead(new Lead(102, "TCS Inc.", "Amit", "Contacted", 68, "9900990099"));
        manager.addLead(new Lead(103, "Wipro", "Neha", "Qualified", 82, "9911881122"));

        
        manager.convertLead(101);

        
        Lead found = manager.search("TCS Inc.");
        System.out.println("Searched Lead by Company: " + (found != null ? found : "Not found"));

        Lead foundByPerson = manager.searchByPerson("Neha");
        System.out.println("Searched Lead by Name: " + (foundByPerson != null ? foundByPerson : "Not found"));

       
        System.out.println("Leads with status 'Contacted':");
        for (Lead l : manager.listLeadsByStatus("Contacted")) System.out.println(l);

        
        System.out.println("Leads with score >= 70:");
        for (Lead l : manager.listLeadsByScore(70)) System.out.println(l);

        
        System.out.println("Total conversions this week: " + manager.conversionsThisWeek());

        
        System.out.println("All users in the system:");
        manager.showUsers();
    }
}

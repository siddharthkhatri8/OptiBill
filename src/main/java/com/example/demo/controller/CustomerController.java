package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Prescription;
import com.example.demo.repository.PrescriptionRepository;
import java.time.LocalDate;
import java.util.List;


import com.example.demo.entity.Bill;
import com.example.demo.repository.BillRepository;

import com.example.demo.dto.CustomerDTO;





import com.example.demo.entity.Customer;
import com.example.demo.repository.CustomerRepository;

import com.example.demo.entity.Frame;
import com.example.demo.repository.FrameRepository;

import com.example.demo.entity.Lens;
import com.example.demo.repository.LensRepository;

import com.example.demo.entity.Brand;
import com.example.demo.repository.BrandRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;





@Controller
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private PrescriptionRepository prescriptionRepository;
    
    @Autowired
    private BillRepository billRepository;
    
    @Autowired
    private FrameRepository frameRepository;
    
    @Autowired
    private LensRepository lensRepository;
    
    @Autowired
    private BrandRepository brandRepository;
    
    
    
    	
    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }






    @GetMapping("/customer/add")
    public String addCustomerForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "customer-add";
    }

    @PostMapping("/customer/save")
    public String saveCustomer(@ModelAttribute Customer customer) {
        customerRepository.save(customer);
        return "redirect:/customers";
    }

    
    @GetMapping("/customers")
    public String viewCustomers(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        int pageSize = 5;

        Pageable pageable = PageRequest.of(page, pageSize);

        Page<Customer> customerPage =
                customerRepository.findByNameContainingIgnoreCaseOrPhoneContaining(
                        keyword, keyword, pageable);

        model.addAttribute("customers", customerPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", customerPage.getTotalPages());
        model.addAttribute("keyword", keyword);

        return "customer-list";
    }


    
    @GetMapping("/customer/edit/{id}")
    public String editCustomer(@PathVariable Long id, Model model) {
        Customer customer = customerRepository.findById(id).orElse(null);
        model.addAttribute("customer", customer);
        return "customer-edit";
    }

    @PostMapping("/customer/update")
    public String updateCustomer(@ModelAttribute Customer customer) {
        customerRepository.save(customer);
        return "redirect:/customers";
    }
    
    @GetMapping("/prescription/{customerId}")
    public String showPrescriptionForm(@PathVariable Long customerId, Model model) {
        Prescription prescription = new Prescription();
        Customer customer = customerRepository.findById(customerId).orElse(null);

        prescription.setCustomer(customer);
        prescription.setPrescriptionDate(LocalDate.now());

        model.addAttribute("prescription", prescription);
        return "prescription-form";
    }

    @PostMapping("/prescription/save")
    public String savePrescription(@ModelAttribute Prescription prescription) {
        prescriptionRepository.save(prescription);
        return "redirect:/customers";
    }
    
    @GetMapping("/prescription/history/{customerId}")
    public String prescriptionHistory(@PathVariable Long customerId, Model model) {

        Customer customer = customerRepository.findById(customerId).orElse(null);
        model.addAttribute("customer", customer);
        model.addAttribute("prescriptions",
                prescriptionRepository.findByCustomer(customer));

        return "prescription-history";
    }
    
    @GetMapping("/customer/delete/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerRepository.deleteById(id);
        return "redirect:/customers";
    }
    
    @GetMapping("/customer/search")
    public String searchCustomerPage() {
        return "customer-search";
    }

    @GetMapping("/customer/search/result")
    public String searchCustomerResult(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String phone,
            Model model) {

        if (name != null && !name.isEmpty()) {
            model.addAttribute("customers",
                    customerRepository.findByNameContainingIgnoreCase(name));
        } else if (phone != null && !phone.isEmpty()) {
            model.addAttribute("customers",
                    customerRepository.findByPhoneContaining(phone));
        }

        return "customer-search-result";
    }
    
    
    @GetMapping("/customer/dashboard/{id}")
    public String customerDashboard(@PathVariable Long id, Model model) {

        Customer customer = customerRepository.findById(id).orElse(null);

        var prescriptions =
                prescriptionRepository.findByCustomerOrderByPrescriptionDateDesc(customer);

        model.addAttribute("customer", customer);
        model.addAttribute("prescriptions", prescriptions);
        model.addAttribute("totalPrescriptions", prescriptions.size());

        if (!prescriptions.isEmpty()) {
            model.addAttribute("latest", prescriptions.get(0));
        }

        return "customer-dashboard";
    }
    
    
    @GetMapping("/billing/new")
    public String createInvoiceForm(Model model) {

        Bill bill = new Bill();
        bill.setBillDate(LocalDate.now());

        model.addAttribute("bill", bill);
        model.addAttribute("customers", customerRepository.findAll());

        return "billing-form";
    }
    
    @PostMapping("/billing/save")
    public String saveInvoice(
            @ModelAttribute Bill bill,
            @RequestParam("customerId") Long customerId) {

        Customer customer = customerRepository.findById(customerId).orElse(null);
        bill.setCustomer(customer);

        double subtotal = bill.getFrameAmount() + bill.getLensAmount();
        double discount = bill.getDiscount();
        double discountedAmount = subtotal - discount;

        double gst = discountedAmount * 0.18;
        double total = discountedAmount + gst;

        bill.setSubtotal(subtotal);
        bill.setGst(gst);
        bill.setTotalAmount(total);

        billRepository.save(bill);

        return "redirect:/invoice/" + bill.getId();
    }
    
    
    @GetMapping("/api/customers/search")
    @ResponseBody
    public List<CustomerDTO> searchCustomers(@RequestParam String keyword) {

        List<Customer> customers =
                customerRepository.findTop5ByNameContainingIgnoreCase(keyword);

        return customers.stream().map(c -> {
            CustomerDTO dto = new CustomerDTO();

            dto.setId(c.getId());
            dto.setName(c.getName());
            dto.setPhone(c.getPhone());

            // DV
            dto.setDvRightSph(c.getDvRightSph());
            dto.setDvRightCyl(c.getDvRightCyl());
            dto.setDvRightAxis(c.getDvRightAxis());

            dto.setDvLeftSph(c.getDvLeftSph());
            dto.setDvLeftCyl(c.getDvLeftCyl());
            dto.setDvLeftAxis(c.getDvLeftAxis());

            // NV
            dto.setNvRightSph(c.getNvRightSph());
            dto.setNvRightCyl(c.getNvRightCyl());
            dto.setNvRightAxis(c.getNvRightAxis());

            dto.setNvLeftSph(c.getNvLeftSph());
            dto.setNvLeftCyl(c.getNvLeftCyl());
            dto.setNvLeftAxis(c.getNvLeftAxis());

            // ADD
            dto.setAddRight(c.getAddRight());
            dto.setAddLeft(c.getAddLeft());

            return dto;
        }).toList();
    }



    
//    @GetMapping("/api/customers/search")
//    @ResponseBody
//    public List<Customer> searchCustomers(@RequestParam String keyword) {
//        return customerRepository
//                .findTop5ByNameContainingIgnoreCase(keyword);
//    }



    
    
    @GetMapping("/billing/{customerId}")
    public String showBillingForm(@PathVariable Long customerId, Model model) {

        Customer customer = customerRepository.findById(customerId).orElse(null);

        Bill bill = new Bill();
        bill.setCustomer(customer);
        bill.setBillDate(LocalDate.now());

        model.addAttribute("bill", bill);
        return "billing-form";
    }

//    @PostMapping("/billing/save")
//    public String saveBill(@ModelAttribute Bill bill) {
//
//        double subtotal = bill.getFrameAmount() + bill.getLensAmount();
//        double gst = subtotal * 0.18; // 18% GST
//        double total = subtotal + gst;
//
//        bill.setGst(gst);
//        bill.setTotalAmount(total);
//
//        billRepository.save(bill);
//        return "redirect:/customers";
//    }
    
    @GetMapping("/invoice/{billId}")
    public String viewInvoice(@PathVariable Long billId, Model model) {

        Bill bill = billRepository.findById(billId).orElse(null);

        model.addAttribute("bill", bill);
        model.addAttribute("customer", bill.getCustomer());

        return "invoice-view";
    }
    
    @GetMapping("/prescription/edit/{id}")
    public String editPrescription(@PathVariable Long id, Model model) {

        Prescription prescription =
                prescriptionRepository.findById(id).orElse(null);

        model.addAttribute("prescription", prescription);
        return "prescription-edit";
    }

    @PostMapping("/prescription/update")
    public String updatePrescription(@ModelAttribute Prescription prescription) {

        prescriptionRepository.save(prescription);

        Long customerId = prescription.getCustomer().getId();
        return "redirect:/prescription/history/" + customerId;
    }
    
    @GetMapping("/prescription/delete/{id}")
    public String deletePrescription(@PathVariable Long id) {

        Prescription prescription =
                prescriptionRepository.findById(id).orElse(null);

        Long customerId = prescription.getCustomer().getId();

        prescriptionRepository.deleteById(id);

        return "redirect:/prescription/history/" + customerId;
    }
    
    
    @GetMapping("/prescription/compare/{customerId}")
    public String comparePrescriptions(@PathVariable Long customerId, Model model) {

        Customer customer = customerRepository.findById(customerId).orElse(null);
        model.addAttribute("customer", customer); // ✅ ALWAYS ADD CUSTOMER

        var prescriptions =
                prescriptionRepository.findTop2ByCustomerOrderByPrescriptionDateDesc(customer);

        if (prescriptions.size() < 2) {
            model.addAttribute("message",
                    "At least two prescriptions are required for comparison.");
            return "prescription-compare";
        }

        model.addAttribute("newPres", prescriptions.get(0));
        model.addAttribute("oldPres", prescriptions.get(1));

        return "prescription-compare";
    }
    
    @GetMapping("/customer/visits/{id}")
    public String customerVisitHistory(@PathVariable Long id, Model model) {

        Customer customer = customerRepository.findById(id).orElse(null);

        model.addAttribute("customer", customer);
        model.addAttribute("prescriptions",
                prescriptionRepository.findByCustomerOrderByPrescriptionDateDesc(customer));
        model.addAttribute("bills",
                billRepository.findByCustomerOrderByBillDateDesc(customer));

        return "customer-visit-history";
    }
    
    @GetMapping("/alerts/high-power")
    public String highPowerAlert(Model model) {

        var prescriptions = prescriptionRepository.findAll();

        List<Prescription> highPowerList = prescriptions.stream()
            .filter(p -> {
                try {
                    double r = Double.parseDouble(p.getRightSph());
                    double l = Double.parseDouble(p.getLeftSph());
                    return Math.abs(r) >= 6.0 || Math.abs(l) >= 6.0;
                } catch (Exception e) {
                    return false;
                }
            })
            .toList();

        model.addAttribute("alerts", highPowerList);

        return "high-power-alert";
    }
    
    @GetMapping("/prescription/latest/{customerId}")
    public String latestPrescription(@PathVariable Long customerId, Model model) {

        Customer customer = customerRepository.findById(customerId).orElse(null);
        model.addAttribute("customer", customer);

        var latestPrescription =
                prescriptionRepository.findTopByCustomerOrderByPrescriptionDateDesc(customer);

        if (latestPrescription.isPresent()) {
            model.addAttribute("prescription", latestPrescription.get());
        } else {
            model.addAttribute("message", "No prescription found for this customer.");
        }

        return "latest-prescription";
    }
    
    @GetMapping("/customer/profile/{id}")
    public String customerProfile(@PathVariable Long id, Model model) {

        Customer customer = customerRepository.findById(id).orElse(null);
        model.addAttribute("customer", customer);

        var prescriptions =
                prescriptionRepository.findByCustomerOrderByPrescriptionDateDesc(customer);
        model.addAttribute("totalPrescriptions", prescriptions.size());

        if (!prescriptions.isEmpty()) {
            model.addAttribute("latestPrescription", prescriptions.get(0));
        }

        var bills = billRepository.findByCustomer(customer);
        model.addAttribute("totalBills", bills.size());

        return "customer-profile";
    }
    
    @GetMapping("/customer/notes/{id}")
    public String customerNotes(@PathVariable Long id, Model model) {

        Customer customer = customerRepository.findById(id).orElse(null);
        model.addAttribute("customer", customer);

        return "customer-notes";
    }

    @PostMapping("/customer/notes/save")
    public String saveCustomerNotes(@ModelAttribute Customer customer) {

        customerRepository.save(customer);
        return "redirect:/customer/profile/" + customer.getId();
    }
    
    @GetMapping("/prescription/print/{id}")
    public String printPrescription(@PathVariable Long id, Model model) {

        Prescription prescription =
                prescriptionRepository.findById(id).orElse(null);

        model.addAttribute("prescription", prescription);
        model.addAttribute("customer", prescription.getCustomer());

        return "prescription-print";
    }
    
    @GetMapping("/followup/reminders")
    public String followUpReminders(Model model) {

        LocalDate sixMonthsAgo = LocalDate.now().minusMonths(6);

        List<Prescription> reminders =
                prescriptionRepository.findByPrescriptionDateBefore(sixMonthsAgo);

        model.addAttribute("reminders", reminders);
        model.addAttribute("date", sixMonthsAgo);

        return "followup-reminders";
    }
    
    @GetMapping("/frame/add")
    public String addFrameForm(Model model) {
        model.addAttribute("frame", new Frame());
        return "frame-add";
    }

    @PostMapping("/frame/save")
    public String saveFrame(@ModelAttribute Frame frame) {
        frameRepository.save(frame);
        return "redirect:/frame/list";
    }

    @GetMapping("/frame/list")
    public String frameList(Model model) {
        model.addAttribute("frames", frameRepository.findAll());
        return "frame-list";
    }
    
    @GetMapping("/lens/add")
    public String addLensForm(Model model) {
        model.addAttribute("lens", new Lens());
        return "lens-add";
    }

    @PostMapping("/lens/save")
    public String saveLens(@ModelAttribute Lens lens) {
        lensRepository.save(lens);
        return "redirect:/lens/list";
    }

    @GetMapping("/lens/list")
    public String lensList(Model model) {
        model.addAttribute("lenses", lensRepository.findAll());
        return "lens-list";
    }
    
    
    @GetMapping("/brand/add")
    public String addBrandForm(Model model) {
        model.addAttribute("brand", new Brand());
        return "brand-add";
    }

    @PostMapping("/brand/save")
    public String saveBrand(@ModelAttribute Brand brand) {
        brandRepository.save(brand);
        return "redirect:/brand/list";
    }

    @GetMapping("/brand/list")
    public String brandList(Model model) {
        model.addAttribute("brands", brandRepository.findAll());
        return "brand-list";
    }
    
    @GetMapping("/product/list")
    public String productList(Model model) {

        model.addAttribute("frames", frameRepository.findAll());
        model.addAttribute("lenses", lensRepository.findAll());

        return "product-list";
    }
    
    @GetMapping("/frame/edit/{id}")
    public String editFrame(@PathVariable Long id, Model model) {
        Frame frame = frameRepository.findById(id).orElse(null);
        model.addAttribute("frame", frame);
        return "frame-edit";
    }

    @PostMapping("/frame/update")
    public String updateFrame(@ModelAttribute Frame frame) {
        frameRepository.save(frame);
        return "redirect:/frame/list";
    }
    
    @GetMapping("/lens/edit/{id}")
    public String editLens(@PathVariable Long id, Model model) {
        Lens lens = lensRepository.findById(id).orElse(null);
        model.addAttribute("lens", lens);
        return "lens-edit";
    }

    @PostMapping("/lens/update")
    public String updateLens(@ModelAttribute Lens lens) {
        lensRepository.save(lens);
        return "redirect:/lens/list";
    }
    
    @GetMapping("/frame/delete/{id}")
    public String deleteFrame(@PathVariable Long id) {
        frameRepository.deleteById(id);
        return "redirect:/frame/list";
    }
    
    @GetMapping("/lens/delete/{id}")
    public String deleteLens(@PathVariable Long id) {
        lensRepository.deleteById(id);
        return "redirect:/lens/list";
    }
    
    @GetMapping("/frame/stockin/{id}")
    public String frameStockInForm(@PathVariable Long id, Model model) {
        Frame frame = frameRepository.findById(id).orElse(null);
        model.addAttribute("frame", frame);
        return "frame-stockin";
    }

    @PostMapping("/frame/stockin")
    public String saveFrameStockIn(@RequestParam Long id,
                                   @RequestParam int quantity) {

        Frame frame = frameRepository.findById(id).orElse(null);
        frame.setStock(frame.getStock() + quantity);
        frameRepository.save(frame);

        return "redirect:/frame/list";
    }
    
    @GetMapping("/lens/stockin/{id}")
    public String lensStockInForm(@PathVariable Long id, Model model) {
        Lens lens = lensRepository.findById(id).orElse(null);
        model.addAttribute("lens", lens);
        return "lens-stockin";
    }

    @PostMapping("/lens/stockin")
    public String saveLensStockIn(@RequestParam Long id,
                                  @RequestParam int quantity) {

        Lens lens = lensRepository.findById(id).orElse(null);
        lens.setStock(lens.getStock() + quantity);
        lensRepository.save(lens);

        return "redirect:/lens/list";
    }
    
    @GetMapping("/frame/stockout/{id}")
    public String frameStockOutForm(@PathVariable Long id, Model model) {
        Frame frame = frameRepository.findById(id).orElse(null);
        model.addAttribute("frame", frame);
        return "frame-stockout";
    }

    @PostMapping("/frame/stockout")
    public String saveFrameStockOut(@RequestParam Long id,
                                    @RequestParam int quantity,
                                    Model model) {

        Frame frame = frameRepository.findById(id).orElse(null);

        if (quantity > frame.getStock()) {
            model.addAttribute("error", "Stock not sufficient");
            model.addAttribute("frame", frame);
            return "frame-stockout";
        }

        frame.setStock(frame.getStock() - quantity);
        frameRepository.save(frame);

        return "redirect:/frame/list";
    }
    
    @GetMapping("/lens/stockout/{id}")
    public String lensStockOutForm(@PathVariable Long id, Model model) {
        Lens lens = lensRepository.findById(id).orElse(null);
        model.addAttribute("lens", lens);
        return "lens-stockout";
    }

    @PostMapping("/lens/stockout")
    public String saveLensStockOut(@RequestParam Long id,
                                   @RequestParam int quantity,
                                   Model model) {

        Lens lens = lensRepository.findById(id).orElse(null);

        if (quantity > lens.getStock()) {
            model.addAttribute("error", "Stock not sufficient");
            model.addAttribute("lens", lens);
            return "lens-stockout";
        }

        lens.setStock(lens.getStock() - quantity);
        lensRepository.save(lens);

        return "redirect:/lens/list";
    }
    
    @GetMapping("/sales/summary")
    public String salesSummary(Model model) {

        List<Bill> allBills = billRepository.findAll();

        double totalSales = allBills.stream()
                .mapToDouble(Bill::getTotalAmount)
                .sum();

        LocalDate today = LocalDate.now();
        List<Bill> todayBills = billRepository.findByBillDate(today);

        double todaySales = todayBills.stream()
                .mapToDouble(Bill::getTotalAmount)
                .sum();

        model.addAttribute("totalBills", allBills.size());
        model.addAttribute("totalSales", totalSales);
        model.addAttribute("todaySales", todaySales);
        model.addAttribute("bills", allBills);

        return "sales-summary";
    }
    
    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {

        long totalCustomers = customerRepository.count();
        long totalPrescriptions = prescriptionRepository.count();
        long totalBills = billRepository.count();
        long totalFrames = frameRepository.count();
        long totalLenses = lensRepository.count();

        double totalSales = billRepository.findAll().stream()
                .mapToDouble(Bill::getTotalAmount)
                .sum();

        model.addAttribute("totalCustomers", totalCustomers);
        model.addAttribute("totalPrescriptions", totalPrescriptions);
        model.addAttribute("totalBills", totalBills);
        model.addAttribute("totalFrames", totalFrames);
        model.addAttribute("totalLenses", totalLenses);
        model.addAttribute("totalSales", totalSales);

        return "admin-dashboard";
    }
    
    @GetMapping("/dashboard")
    public String mainDashboard(Model model) {

        long totalCustomers = customerRepository.count();

        LocalDate today = LocalDate.now();

        double todaySales = billRepository.findByBillDate(today)
                .stream()
                .mapToDouble(Bill::getTotalAmount)
                .sum();

        model.addAttribute("totalCustomers", totalCustomers);
        model.addAttribute("todaySales", todaySales);

        return "dashboard";
    }







    
    




























}

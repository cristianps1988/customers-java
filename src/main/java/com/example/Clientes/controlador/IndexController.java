package com.example.Clientes.controlador;
import com.example.Clientes.modelo.Customer;
import com.example.Clientes.servicio.CustomerService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.cell.PropertyValueFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.control.*;



@Component
public class IndexController implements Initializable {
    private static final Logger logger =
            LoggerFactory.getLogger(IndexController.class);
    @Autowired
    private CustomerService customerService;

    @FXML
    private TableView<Customer> customerTable;

    @FXML
    private TableColumn<Customer, Integer> customerIdColumn;

    @FXML
    private TableColumn<Customer, String> customerNameColumn;

    @FXML
    private TableColumn<Customer, String> customerAddressColumn;

    @FXML
    private TableColumn<Customer, String> customerPhoneColumn;

    @FXML
    private TableColumn<Customer,String> customerEmailColumn;

    @FXML
    private TableColumn<Customer,String> customerCityColumn;

    @FXML
    private TableColumn<Customer,String> customerCountryColumn;


    private final ObservableList<Customer> customerList =
            FXCollections.observableArrayList();

    @FXML
    private TextField txtName;
    @FXML
    private  TextField txtAddress;
    @FXML
    private  TextField txtPhone;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtCity;
    @FXML
    private  TextField txtCountry;

    private Integer internalCustomerId;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        customerTable.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        configureColumns();
        listCustomers();

    }
    private void configureColumns(){
        customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        customerNameColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        customerAddressColumn.setCellValueFactory(new PropertyValueFactory<>("customerAddress"));
        customerPhoneColumn.setCellValueFactory(new PropertyValueFactory<>("customerPhone"));
        customerEmailColumn.setCellValueFactory(new PropertyValueFactory<>("customerEmail"));
        customerCityColumn.setCellValueFactory(new PropertyValueFactory<>("customerCity"));
        customerCountryColumn.setCellValueFactory(new  PropertyValueFactory<>("customerCountry"));
    }
    private void listCustomers(){
        logger.info("Executing customer listing");
        customerList.clear();
        customerList.addAll(customerService.listCustomers());
        customerTable.setItems(customerList);
    }

    public void addCustomer(){
        if(txtName.getText().isEmpty()){
            showMessage("Validation Error","You must provide a customer name");
            txtName.requestFocus();
            return;
        }
        else {
            var customer = new Customer();
            collectFormData(customer);
            customer.setCustomerId(null);
            customerService.saveCustomer(customer);
            showMessage("Information","Customer Added");
            clearForm();
            listCustomers();
        }
    }


    public void modifyCustomer(){
        if(internalCustomerId==null){
            showMessage("Information","You must select a customer record ");
            return;
        }
        if(txtName.getText().isEmpty()){
            showMessage("Validation Error","You must enter a customer");
            txtName.requestFocus();
            return;
        }
        var customer=new Customer();
        collectFormData(customer);
        customerService.saveCustomer(customer);
        showMessage("Information","Customer Modified");
        clearForm();
        listCustomers();


    }

    public  void deleteCustomer(){
            var customer=customerTable.getSelectionModel().getSelectedItem();
            if(customer!=null){
                logger.info("Record to delete:  "+customer.toString());
                customerService.deleteCustomer(customer);
                showMessage("Information","Customer Deleted: "+customer.getCustomerId());
                clearForm();
                listCustomers();
            }else {
                showMessage("Error","No customer selected");
            }

    }

    public void loadCustomerToForm() {
            Customer customer = customerTable.getSelectionModel().getSelectedItem();
            if (customer != null) {
            internalCustomerId = customer.getCustomerId();
            txtName.setText(customer.getCustomerName());
            txtAddress.setText(customer.getCustomerAddress());
            txtPhone.setText(customer.getCustomerPhone());
            txtEmail.setText(customer.getCustomerEmail());
            txtCity.setText(customer.getCustomerCity());
            txtCountry.setText(customer.getCustomerCountry());
        }
    }



    private void showMessage(String title,String message){
        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    public void  clearForm(){
        internalCustomerId=null;
        txtName.clear();
        txtAddress.clear();
        txtPhone.clear();
        txtEmail.clear();
        txtCity.clear();
        txtCountry.clear();
    }

    private void  collectFormData(Customer customer){

        if(internalCustomerId!=null){
            customer.setCustomerId(internalCustomerId);
        }

         customer.setCustomerName(txtName.getText());
         customer.setCustomerAddress(txtAddress.getText());
         customer.setCustomerPhone(txtPhone.getText());
         customer.setCustomerEmail(txtEmail.getText());
         customer.setCustomerCity(txtCity.getText());
         customer.setCustomerCountry(txtCountry.getText());
    }


}

    package model;

    import enums.NGOCategory;
    import enums.NGOStatus;
    import enums.Role;

    public class NGO {

        private int ngoId;
        private String ngoName;
        private String registrationNumber;
        private String email;
        private String phone;
        private String password;
        private String address;
        private String city;
        private String state;
        private String pincode;
        private NGOCategory category;
        private String description;
        private String website;

        private NGOStatus status;
        private Role role;
        public NGO() {
        }

        public NGO(int ngoId,
                   String ngoName,
                   String registrationNumber,
                   String email,
                   String phone,
                   String password,
                   String address,
                   String city,
                   String state,
                   String pincode,
                   NGOCategory category,
                   String description,
                   String website,
                   NGOStatus status,
                   Role role) {

            this.ngoId = ngoId;
            this.ngoName = ngoName;
            this.registrationNumber = registrationNumber;
            this.email = email;
            this.phone = phone;
            this.password = password;
            this.address = address;
            this.city = city;
            this.state = state;
            this.pincode = pincode;
            this.category = category;
            this.description = description;
            this.website = website;
            this.status = status;
            this.role=role;
        }

        public Role getRole() {
            return role;
        }
        public void setRole(Role role){
            this.role=role;
        }

        public int getNgoId() {
            return ngoId;
        }

        public void setNgoId(int ngoId) {
            this.ngoId = ngoId;
        }

        public String getNgoName() {
            return ngoName;
        }

        public void setNgoName(String ngoName) {
            this.ngoName = ngoName;
        }

        public String getRegistrationNumber() {
            return registrationNumber;
        }

        public void setRegistrationNumber(String registrationNumber) {
            this.registrationNumber = registrationNumber;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getPincode() {
            return pincode;
        }

        public void setPincode(String pincode) {
            this.pincode = pincode;
        }

        public NGOCategory getCategory() {
            return category;
        }

        public void setCategory(NGOCategory category) {
            this.category = category;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getWebsite() {
            return website;
        }

        public void setWebsite(String website) {
            this.website = website;
        }

        public NGOStatus getStatus() {
            return status;
        }

        public void setStatus(NGOStatus status) {
            this.status = status;
        }

        @Override
        public String toString() {
            return "NGO{" +
                    "ngoId=" + ngoId +
                    ", ngoName='" + ngoName + '\'' +
                    ", registrationNumber='" + registrationNumber + '\'' +
                    ", email='" + email + '\'' +
                    ", phone='" + phone + '\'' +
                    ", address='" + address + '\'' +
                    ", city='" + city + '\'' +
                    ", state='" + state + '\'' +
                    ", category='" + category + '\'' +
                    ", status='" + status + '\'' +
                    '}';
        }
    }
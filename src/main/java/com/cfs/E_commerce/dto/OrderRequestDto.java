package com.cfs.E_commerce.dto;

public class OrderRequestDto {
    public class OrderRequest {
        private Double amount;
        private String status;
        private Long userId;


        public Double getAmount() {
            return amount;
        }

        public void setAmount(Double amount) {
            this.amount = amount;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public Long getUserId() {
            return userId;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }
    }


}


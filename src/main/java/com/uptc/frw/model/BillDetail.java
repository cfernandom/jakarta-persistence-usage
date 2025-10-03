package com.uptc.frw.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "DETALLES_COMPRA")
public class BillDetail {
    @Id
    @Column(name = "ID_DETALLE")
    private long id;
    @Column(name = "ID_COMPRA")
    private long BillId;
    @Column(name = "ID_LIBRO")
    private long BookId;
    @Column(name = "CANTIDAD")
    private int quantity;

    public BillDetail() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getBillId() {
        return BillId;
    }

    public void setBillId(long billId) {
        BillId = billId;
    }

    public long getBookId() {
        return BookId;
    }

    public void setBookId(long bookId) {
        BookId = bookId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "BillDetail{" +
                "id=" + id +
                ", BillId=" + BillId +
                ", BookId=" + BookId +
                ", quantity=" + quantity +
                '}';
    }
}

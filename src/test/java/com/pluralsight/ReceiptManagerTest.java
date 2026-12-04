package com.pluralsight;

import com.pluralsight.receipt.ReceiptManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptManagerTest {

    @Test
    void saveReceiptWithNullOrderThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> ReceiptManager.saveReceipt(null));
    }
}
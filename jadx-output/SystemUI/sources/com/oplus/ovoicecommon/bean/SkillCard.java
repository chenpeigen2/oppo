package com.oplus.ovoicecommon.bean;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SkillCard implements ISkillCard {
    public CardPayload mPayload;

    @Override // com.oplus.ovoicecommon.bean.ISkillCard
    public String getCardType() {
        return this.mPayload.mCardType;
    }

    public CardPayload getPayload() {
        return this.mPayload;
    }

    public void setPayload(CardPayload cardPayload) {
        this.mPayload = cardPayload;
    }

    public final String toString() {
        return CarZone$$ExternalSyntheticOutline0.m("{\"cardType\":\"", getCardType(), "\", \"payload\":", getPayload().toString(), "}");
    }
}

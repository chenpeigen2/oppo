package com.oplus.ovoicecommon.bean;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TTSPayload extends CardPayload {
    public String mTtsText;

    public String getTtsText() {
        return this.mTtsText;
    }

    public void setTtsText(String str) {
        this.mTtsText = str;
    }

    public final String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("{\"ttsText\":\"", this.mTtsText, "\"}");
    }
}

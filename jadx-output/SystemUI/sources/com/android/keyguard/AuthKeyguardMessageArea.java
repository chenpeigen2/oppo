package com.android.keyguard;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthKeyguardMessageArea extends KeyguardMessageArea {
    public AuthKeyguardMessageArea(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.android.keyguard.KeyguardMessageArea, com.android.keyguard.SecurityMessageDisplay
    public /* bridge */ /* synthetic */ void setNextMessageColor(ColorStateList colorStateList) {
        super.setNextMessageColor(colorStateList);
    }

    @Override // com.android.keyguard.KeyguardMessageArea
    public final void updateTextColor() {
        setTextColor(ColorStateList.valueOf(-1));
    }
}

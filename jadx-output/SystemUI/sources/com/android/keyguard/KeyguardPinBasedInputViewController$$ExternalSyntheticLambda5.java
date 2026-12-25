package com.android.keyguard;

import android.content.res.Resources;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardPinBasedInputViewController$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ KeyguardPinBasedInputViewController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws Resources.NotFoundException {
        this.f$0.setKeyboardBasedFocusOutline(((Boolean) obj).booleanValue());
    }
}

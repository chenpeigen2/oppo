package com.android.systemui.keyboard.stickykeys.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StickyKeysRepositoryImpl$stickyKeys$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ StickyKeysRepositoryImpl f$0;
    public /* synthetic */ StickyKeysRepositoryImpl$stickyKeys$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StickyKeysRepositoryImpl stickyKeysRepositoryImpl = this.f$0;
        stickyKeysRepositoryImpl.inputManager.unregisterStickyModifierStateListener(this.f$1);
        return Unit.INSTANCE;
    }
}

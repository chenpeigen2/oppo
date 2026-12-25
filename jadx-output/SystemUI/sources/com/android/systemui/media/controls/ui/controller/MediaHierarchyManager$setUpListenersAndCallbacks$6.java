package com.android.systemui.media.controls.ui.controller;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final /* synthetic */ class MediaHierarchyManager$setUpListenersAndCallbacks$6 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((MediaHierarchyManager) this.receiver).updateUserVisibility();
        return Unit.INSTANCE;
    }
}

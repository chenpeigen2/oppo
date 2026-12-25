package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider.CardsElement;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider.DWAColumnElement;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider.DWARowElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmartspaceElementProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SmartspaceElementProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SmartspaceElementProvider smartspaceElementProvider = this.f$0;
        LockscreenElementKeys.Smartspace.DWA.SmallClock smallClock = LockscreenElementKeys.Smartspace.DWA.SmallClock.INSTANCE;
        SmartspaceElementProvider.DWAColumnElement dWAColumnElement = smartspaceElementProvider.new DWAColumnElement(smallClock.getColumn(), false);
        SmartspaceElementProvider.DWARowElement dWARowElement = smartspaceElementProvider.new DWARowElement(smallClock.getRow(), false);
        LockscreenElementKeys.Smartspace.DWA.LargeClock largeClock = LockscreenElementKeys.Smartspace.DWA.LargeClock.INSTANCE;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new MovableLockscreenElement[]{dWAColumnElement, dWARowElement, smartspaceElementProvider.new DWARowElement(largeClock.getAbove(), true), smartspaceElementProvider.new DWARowElement(largeClock.getBelow(), true), smartspaceElementProvider.new CardsElement()});
    }
}

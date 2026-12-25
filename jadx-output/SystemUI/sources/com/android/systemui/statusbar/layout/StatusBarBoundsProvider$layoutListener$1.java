package com.android.systemui.statusbar.layout;

import android.view.View;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1;
import com.android.systemui.statusbar.layout.StatusBarBoundsProvider;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarBoundsProvider$layoutListener$1 implements View.OnLayoutChangeListener {
    public /* synthetic */ StatusBarBoundsProvider this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        BoundsPair boundsPair = new BoundsPair(this.this$0.getVisibleStartSideBounds(), this.this$0.getVisibleEndSideBounds());
        if (Intrinsics.areEqual(this.this$0.previousBounds, boundsPair)) {
            return;
        }
        this.this$0.previousBounds = boundsPair;
        Iterator<E> it = this.this$0.changeListeners.iterator();
        while (it.hasNext()) {
            ((StatusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1) ((StatusBarBoundsProvider.BoundsChangeListener) it.next())).onStatusBarBoundsChanged(boundsPair);
        }
    }
}

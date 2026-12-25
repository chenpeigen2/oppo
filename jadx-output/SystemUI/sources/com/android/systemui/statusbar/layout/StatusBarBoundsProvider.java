package com.android.systemui.statusbar.layout;

import android.graphics.Rect;
import android.view.View;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.systemui.util.ListenerSet;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarBoundsProvider {
    private final ListenerSet changeListeners = new ListenerSet();
    private final View endSideContent;
    public boolean isStarted;
    private final View.OnLayoutChangeListener layoutListener;
    private BoundsPair previousBounds;
    private final View startSideContent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BoundsChangeListener {
        void onStatusBarBoundsChanged(BoundsPair boundsPair);
    }

    public StatusBarBoundsProvider(View view, View view2) {
        this.startSideContent = view;
        this.endSideContent = view2;
        this.previousBounds = new BoundsPair(ConvenienceExtensionsKt.getBoundsOnScreen(view), ConvenienceExtensionsKt.getBoundsOnScreen(view2));
        StatusBarBoundsProvider$layoutListener$1 statusBarBoundsProvider$layoutListener$1 = new StatusBarBoundsProvider$layoutListener$1();
        statusBarBoundsProvider$layoutListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.layoutListener = statusBarBoundsProvider$layoutListener$1;
    }

    public final void addChangeListener(BoundsChangeListener boundsChangeListener) {
        this.changeListeners.addIfAbsent(boundsChangeListener);
        ((StatusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1) boundsChangeListener).onStatusBarBoundsChanged(this.previousBounds);
    }

    public final Rect getVisibleEndSideBounds() {
        return ConvenienceExtensionsKt.getBoundsOnScreen(this.endSideContent);
    }

    public final Rect getVisibleStartSideBounds() {
        return ConvenienceExtensionsKt.getBoundsOnScreen(this.startSideContent);
    }

    public final void start() {
        if (this.isStarted) {
            return;
        }
        this.isStarted = true;
        this.startSideContent.addOnLayoutChangeListener(this.layoutListener);
        this.endSideContent.addOnLayoutChangeListener(this.layoutListener);
    }

    public final void stop() {
        this.isStarted = false;
        this.startSideContent.removeOnLayoutChangeListener(this.layoutListener);
        this.endSideContent.removeOnLayoutChangeListener(this.layoutListener);
    }
}

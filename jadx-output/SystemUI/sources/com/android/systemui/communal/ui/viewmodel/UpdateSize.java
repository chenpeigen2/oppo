package com.android.systemui.communal.ui.viewmodel;

import android.appwidget.AppWidgetHostView;
import android.util.SizeF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UpdateSize implements Request {
    private final SizeF size;
    private final AppWidgetHostView view;

    public UpdateSize(SizeF sizeF, AppWidgetHostView appWidgetHostView) {
        this.size = sizeF;
        this.view = appWidgetHostView;
    }

    public final SizeF component1() {
        return this.size;
    }

    public final AppWidgetHostView component2() {
        return this.view;
    }

    public final UpdateSize copy(SizeF sizeF, AppWidgetHostView appWidgetHostView) {
        return new UpdateSize(sizeF, appWidgetHostView);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateSize)) {
            return false;
        }
        UpdateSize updateSize = (UpdateSize) obj;
        return Intrinsics.areEqual(this.size, updateSize.size) && Intrinsics.areEqual(this.view, updateSize.view);
    }

    public final SizeF getSize() {
        return this.size;
    }

    public final AppWidgetHostView getView() {
        return this.view;
    }

    public final int hashCode() {
        return this.view.hashCode() + (this.size.hashCode() * 31);
    }

    public String toString() {
        return "UpdateSize(size=" + this.size + ", view=" + this.view + ")";
    }
}

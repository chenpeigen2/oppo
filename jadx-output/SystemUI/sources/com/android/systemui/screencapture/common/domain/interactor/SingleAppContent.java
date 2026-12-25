package com.android.systemui.screencapture.common.domain.interactor;

import android.media.projection.IAppContentProjectionCallback;
import com.android.systemui.screencapture.common.domain.model.ScreenCaptureAppContent;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SingleAppContent {
    private final List<ScreenCaptureAppContent> contents;
    private final WeakReference<IAppContentProjectionCallback> projectionCallback;

    public SingleAppContent(List<ScreenCaptureAppContent> list, WeakReference<IAppContentProjectionCallback> weakReference) {
        this.contents = list;
        this.projectionCallback = weakReference;
    }

    public final List<ScreenCaptureAppContent> component1() {
        return this.contents;
    }

    public final WeakReference<IAppContentProjectionCallback> component2() {
        return this.projectionCallback;
    }

    public final SingleAppContent copy(List<ScreenCaptureAppContent> list, WeakReference<IAppContentProjectionCallback> weakReference) {
        return new SingleAppContent(list, weakReference);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleAppContent)) {
            return false;
        }
        SingleAppContent singleAppContent = (SingleAppContent) obj;
        return Intrinsics.areEqual(this.contents, singleAppContent.contents) && Intrinsics.areEqual(this.projectionCallback, singleAppContent.projectionCallback);
    }

    public final List<ScreenCaptureAppContent> getContents() {
        return this.contents;
    }

    public final WeakReference<IAppContentProjectionCallback> getProjectionCallback() {
        return this.projectionCallback;
    }

    public final int hashCode() {
        return this.projectionCallback.hashCode() + (this.contents.hashCode() * 31);
    }

    public String toString() {
        return "SingleAppContent(contents=" + this.contents + ", projectionCallback=" + this.projectionCallback + ")";
    }
}

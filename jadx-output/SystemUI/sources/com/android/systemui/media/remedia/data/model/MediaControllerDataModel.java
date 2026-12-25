package com.android.systemui.media.remedia.data.model;

import android.media.session.MediaController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaControllerDataModel {
    private final MediaController.Callback callback;
    private final MediaController controller;

    public MediaControllerDataModel(MediaController mediaController, MediaController.Callback callback) {
        this.controller = mediaController;
        this.callback = callback;
    }

    public final MediaController component1() {
        return this.controller;
    }

    public final MediaController.Callback component2() {
        return this.callback;
    }

    public final MediaControllerDataModel copy(MediaController mediaController, MediaController.Callback callback) {
        return new MediaControllerDataModel(mediaController, callback);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaControllerDataModel)) {
            return false;
        }
        MediaControllerDataModel mediaControllerDataModel = (MediaControllerDataModel) obj;
        return Intrinsics.areEqual(this.controller, mediaControllerDataModel.controller) && Intrinsics.areEqual(this.callback, mediaControllerDataModel.callback);
    }

    public final MediaController.Callback getCallback() {
        return this.callback;
    }

    public final MediaController getController() {
        return this.controller;
    }

    public final int hashCode() {
        return this.callback.hashCode() + (this.controller.hashCode() * 31);
    }

    public String toString() {
        return "MediaControllerDataModel(controller=" + this.controller + ", callback=" + this.callback + ")";
    }
}

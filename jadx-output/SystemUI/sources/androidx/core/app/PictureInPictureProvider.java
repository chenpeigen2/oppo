package androidx.core.app;

import androidx.core.util.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PictureInPictureProvider extends OnPictureInPictureModeChangedProvider, OnPictureInPictureUiStateChangedProvider, OnUserLeaveHintProvider {
    @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
    /* synthetic */ void addOnPictureInPictureModeChangedListener(Consumer consumer);

    /* synthetic */ void addOnPictureInPictureUiStateChangedListener(Consumer consumer);

    /* synthetic */ void addOnUserLeaveHintListener(Runnable runnable);

    void enterPictureInPictureMode(PictureInPictureParamsCompat pictureInPictureParamsCompat);

    @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
    /* synthetic */ void removeOnPictureInPictureModeChangedListener(Consumer consumer);

    /* synthetic */ void removeOnPictureInPictureUiStateChangedListener(Consumer consumer);

    /* synthetic */ void removeOnUserLeaveHintListener(Runnable runnable);

    void setPictureInPictureParams(PictureInPictureParamsCompat pictureInPictureParamsCompat);
}

package com.oplusos.systemui.aod.mediapanel;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.widget.ImageView;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.oplusos.systemui.common.utils.DrawableUtilsKt;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaControlPanel$setCustomButton$1$runnable$1 implements Runnable {
    public /* synthetic */ Icon $icon;
    public /* synthetic */ Ref$ObjectRef $iconDrawable;
    public /* synthetic */ ImageView $imageView;
    public /* synthetic */ int $indexToButton;
    public /* synthetic */ MediaAction $mediaAction;
    public /* synthetic */ AodMediaControlPanel this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplusos.systemui.aod.mediapanel.AodMediaControlPanel$setCustomButton$1$runnable$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Ref$ObjectRef $iconDrawable;
        public /* synthetic */ ImageView $imageView;
        public /* synthetic */ int $indexToButton;
        public /* synthetic */ MediaAction $mediaAction;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            OplusNotificationLogger.logAodMediaPanel("AodMediaControlPanel", "load uri type drawable finish index = " + this.$indexToButton);
            if (Intrinsics.areEqual(this.$imageView.getTag(), String.valueOf(this.$mediaAction.getMediaActionEx().getUri()))) {
                DrawableUtilsKt.recycleImageViewBitmap(this.$imageView);
                Drawable drawable = (Drawable) this.$iconDrawable.element;
                if (drawable != null) {
                    this.$imageView.setImageDrawable(drawable);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.graphics.drawable.Drawable] */
    @Override // java.lang.Runnable
    public final void run() {
        this.$iconDrawable.element = this.$icon.loadDrawable(this.this$0.context);
        ImageView imageView = this.$imageView;
        int i = this.$indexToButton;
        MediaAction mediaAction = this.$mediaAction;
        Ref$ObjectRef ref$ObjectRef = this.$iconDrawable;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$indexToButton = i;
        anonymousClass1.$imageView = imageView;
        anonymousClass1.$mediaAction = mediaAction;
        anonymousClass1.$iconDrawable = ref$ObjectRef;
        VarHandle.storeStoreFence();
        imageView.post(anonymousClass1);
    }
}

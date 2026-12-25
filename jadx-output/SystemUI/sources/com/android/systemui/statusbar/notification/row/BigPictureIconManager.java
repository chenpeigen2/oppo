package com.android.systemui.statusbar.notification.row;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.Dumpable;
import android.util.Log;
import android.util.Size;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.widget.NotificationDrawableConsumer;
import com.android.internal.widget.NotificationIconManager;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.graphics.ImageLoader;
import com.android.systemui.util.Assert;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BigPictureIconManager implements NotificationIconManager, Dumpable {
    private final CoroutineDispatcher bgDispatcher;
    private final Context context;
    private NotificationDrawableConsumer drawableConsumer;
    private final ImageLoader imageLoader;
    private Job lastLoadingJob;
    private final CoroutineDispatcher mainDispatcher;
    private final CoroutineScope scope;
    private final BigPictureStatsManager statsManager;
    public boolean viewShown;
    private DrawableState displayedState = DrawableState.Initial.INSTANCE;
    public int maxWidth = getMaxWidth();
    public int maxHeight = getMaxHeight();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DrawableState {
        private final Icon icon;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class Empty extends DrawableState {
            public static final Empty INSTANCE = new Empty(null);

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Empty);
            }

            public final int hashCode() {
                return -356686193;
            }

            public String toString() {
                return "Empty";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class FullImage extends DrawableState {
            private final Size drawableSize;
            private final Icon icon;

            public FullImage(Icon icon, Size size) {
                super(icon);
                this.icon = icon;
                this.drawableSize = size;
            }

            public final Icon component1() {
                return this.icon;
            }

            public final Size component2() {
                return this.drawableSize;
            }

            public final FullImage copy(Icon icon, Size size) {
                return new FullImage(icon, size);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof FullImage)) {
                    return false;
                }
                FullImage fullImage = (FullImage) obj;
                return Intrinsics.areEqual(this.icon, fullImage.icon) && Intrinsics.areEqual(this.drawableSize, fullImage.drawableSize);
            }

            public final Size getDrawableSize() {
                return this.drawableSize;
            }

            @Override // com.android.systemui.statusbar.notification.row.BigPictureIconManager.DrawableState
            public Icon getIcon() {
                return this.icon;
            }

            public final int hashCode() {
                return this.drawableSize.hashCode() + (this.icon.hashCode() * 31);
            }

            public String toString() {
                return "FullImage(icon=" + this.icon + ", drawableSize=" + this.drawableSize + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class Initial extends DrawableState {
            public static final Initial INSTANCE = new Initial(null);

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Initial);
            }

            public final int hashCode() {
                return 99151878;
            }

            public String toString() {
                return "Initial";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class PlaceHolder extends DrawableState {
            private final Size drawableSize;
            private final Icon icon;

            public PlaceHolder(Icon icon, Size size) {
                super(icon);
                this.icon = icon;
                this.drawableSize = size;
            }

            public final Icon component1() {
                return this.icon;
            }

            public final Size component2() {
                return this.drawableSize;
            }

            public final PlaceHolder copy(Icon icon, Size size) {
                return new PlaceHolder(icon, size);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PlaceHolder)) {
                    return false;
                }
                PlaceHolder placeHolder = (PlaceHolder) obj;
                return Intrinsics.areEqual(this.icon, placeHolder.icon) && Intrinsics.areEqual(this.drawableSize, placeHolder.drawableSize);
            }

            public final Size getDrawableSize() {
                return this.drawableSize;
            }

            @Override // com.android.systemui.statusbar.notification.row.BigPictureIconManager.DrawableState
            public Icon getIcon() {
                return this.icon;
            }

            public final int hashCode() {
                return this.drawableSize.hashCode() + (this.icon.hashCode() * 31);
            }

            public String toString() {
                return "PlaceHolder(icon=" + this.icon + ", drawableSize=" + this.drawableSize + ")";
            }
        }

        public DrawableState(Icon icon) {
            this.icon = icon;
        }

        public Icon getIcon() {
            return this.icon;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.BigPictureIconManager$updateIcon$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Pair $drawableAndState;
        public /* synthetic */ BigPictureIconManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            BigPictureIconManager.access$applyDrawableAndState(this.this$0, this.$drawableAndState);
        }
    }

    public BigPictureIconManager(Context context, ImageLoader imageLoader, BigPictureStatsManager bigPictureStatsManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2) {
        this.context = context;
        this.imageLoader = imageLoader;
        this.statsManager = bigPictureStatsManager;
        this.scope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.bgDispatcher = coroutineDispatcher2;
    }

    public static final void access$applyDrawableAndState(BigPictureIconManager bigPictureIconManager, Pair pair) {
        DrawableState drawableState;
        bigPictureIconManager.getClass();
        Assert.isMainThread();
        NotificationDrawableConsumer notificationDrawableConsumer = bigPictureIconManager.drawableConsumer;
        if (notificationDrawableConsumer != null) {
            notificationDrawableConsumer.setImageDrawable(pair != null ? (Drawable) pair.getFirst() : null);
        }
        if (pair == null || (drawableState = (DrawableState) pair.getSecond()) == null) {
            drawableState = DrawableState.Empty.INSTANCE;
        }
        bigPictureIconManager.displayedState = drawableState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r5, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$loadImage(com.android.systemui.statusbar.notification.row.BigPictureIconManager r7, android.graphics.drawable.Icon r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$1 r0 = (com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$1 r0 = new com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$1
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L46
            if (r2 == r5) goto L3e
            if (r2 != r4) goto L38
            java.lang.Object r7 = r0.L$1
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r7 = r0.L$0
            android.graphics.drawable.Icon r7 = (android.graphics.drawable.Icon) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7d
        L38:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3e:
            java.lang.Object r8 = r0.L$0
            android.graphics.drawable.Icon r8 = (android.graphics.drawable.Icon) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5f
        L46:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.CoroutineDispatcher r9 = r7.bgDispatcher
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$drawableAndState$1 r2 = new com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$drawableAndState$1
            r2.<init>(r7, r8, r3)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0)
            if (r9 != r1) goto L5f
            goto L7c
        L5f:
            kotlin.Pair r9 = (kotlin.Pair) r9
            kotlinx.coroutines.CoroutineDispatcher r2 = r7.mainDispatcher
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$2 r5 = new com.android.systemui.statusbar.notification.row.BigPictureIconManager$loadImage$2
            r5.<init>(r7, r9, r3)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r5, r0)
            if (r7 != r1) goto L7d
        L7c:
            return r1
        L7d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.BigPictureIconManager.access$loadImage(com.android.systemui.statusbar.notification.row.BigPictureIconManager, android.graphics.drawable.Icon, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    private final String getDebugString() {
        DrawableState drawableState = this.displayedState;
        boolean z = this.drawableConsumer != null;
        boolean z2 = this.viewShown;
        StringBuilder sb = new StringBuilder("{ state:");
        sb.append(drawableState);
        sb.append(", hasConsumer:");
        sb.append(z);
        sb.append(", viewShown:");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m("}", sb, z2);
    }

    private final int getMaxHeight() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.resolver_edge_margin);
    }

    private final int getMaxWidth() {
        return this.context.getResources().getDimensionPixelSize(R.dimen.resolver_elevation);
    }

    public static boolean skipLazyLoading(Icon icon) {
        Integer numValueOf = icon != null ? Integer.valueOf(icon.getType()) : null;
        return (numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 5) || ((numValueOf != null && numValueOf.intValue() == 3) || numValueOf == null);
    }

    public final void cancelJobs() {
        Job job = this.lastLoadingJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
    }

    @Override // android.util.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        ActionReceiver$$ExternalSyntheticOutline1.m("BigPictureIconManager ", getDebugString(), printWriter);
    }

    public final Pair loadImageSync(Icon icon) {
        ImageLoader imageLoader = this.imageLoader;
        Context context = this.context;
        int i = this.maxWidth;
        int i2 = this.maxHeight;
        ImageLoader.Companion companion = ImageLoader.Companion;
        Drawable drawableLoadDrawableSync = imageLoader.loadDrawableSync(icon, context, i, i2, 0);
        if (drawableLoadDrawableSync == null) {
            return null;
        }
        DrawableState drawableState = this.displayedState;
        if (drawableState instanceof DrawableState.PlaceHolder) {
            Size drawableSize = ((DrawableState.PlaceHolder) drawableState).getDrawableSize();
            int width = drawableSize.getWidth();
            int height = drawableSize.getHeight();
            Size size = new Size(drawableLoadDrawableSync.getIntrinsicWidth(), drawableLoadDrawableSync.getIntrinsicHeight());
            int width2 = size.getWidth();
            int height2 = size.getHeight();
            if (width != width2 || height != height2) {
                Log.e("BigPicImageLoader", TimerSpan$$ExternalSyntheticOutline0.m(width2, height2, " X ", ".", FloatList$$ExternalSyntheticOutline0.m("Mismatch in dimensions, when replacing PlaceHolder ", width, height, " X ", " with Drawable ")));
            }
        }
        return new Pair(drawableLoadDrawableSync, new DrawableState.FullImage(icon, new Size(drawableLoadDrawableSync.getIntrinsicWidth(), drawableLoadDrawableSync.getIntrinsicHeight())));
    }

    public final void onViewShown(boolean z) {
        if (this.viewShown != z) {
            this.viewShown = z;
            DrawableState drawableState = this.displayedState;
            Job job = this.lastLoadingJob;
            Job jobLaunchTraced$default = null;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            if (!skipLazyLoading(drawableState.getIcon())) {
                if ((drawableState instanceof DrawableState.PlaceHolder) && z) {
                    jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new BigPictureIconManager$startLoadingJob$1(this, ((DrawableState.PlaceHolder) drawableState).getIcon(), null), 7);
                } else if ((drawableState instanceof DrawableState.FullImage) && !z) {
                    DrawableState.FullImage fullImage = (DrawableState.FullImage) drawableState;
                    jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new BigPictureIconManager$startFreeImageJob$1(this, fullImage.getIcon(), fullImage.getDrawableSize(), null), 7);
                }
            }
            this.lastLoadingJob = jobLaunchTraced$default;
        }
    }

    public Runnable updateIcon(NotificationDrawableConsumer notificationDrawableConsumer, Icon icon) {
        this.drawableConsumer = notificationDrawableConsumer;
        Job job = this.lastLoadingJob;
        Pair pairLoadImageSync = null;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        if (icon != null) {
            if (this.viewShown || skipLazyLoading(icon)) {
                pairLoadImageSync = loadImageSync(icon);
            } else {
                Size sizeLoadSizeSync = this.imageLoader.loadSizeSync(icon, this.context);
                if (sizeLoadSizeSync != null) {
                    int i = this.maxWidth;
                    int i2 = this.maxHeight;
                    if (sizeLoadSizeSync.getWidth() > i || sizeLoadSizeSync.getHeight() > i2) {
                        float fMin = Math.min(i <= 0 ? 1.0f : i / sizeLoadSizeSync.getWidth(), i2 <= 0 ? 1.0f : i2 / sizeLoadSizeSync.getHeight());
                        if (fMin < 1.0f) {
                            sizeLoadSizeSync = new Size((int) (sizeLoadSizeSync.getWidth() * fMin), (int) (sizeLoadSizeSync.getHeight() * fMin));
                        }
                    }
                    PlaceHolderDrawable placeHolderDrawable = new PlaceHolderDrawable(sizeLoadSizeSync.getWidth(), sizeLoadSizeSync.getHeight());
                    pairLoadImageSync = new Pair(placeHolderDrawable, new DrawableState.PlaceHolder(icon, new Size(placeHolderDrawable.getIntrinsicWidth(), placeHolderDrawable.getIntrinsicHeight())));
                }
                if (pairLoadImageSync == null) {
                    pairLoadImageSync = loadImageSync(icon);
                }
            }
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$drawableAndState = pairLoadImageSync;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final void updateMaxImageSizes() {
        this.maxWidth = getMaxWidth();
        this.maxHeight = getMaxHeight();
    }
}

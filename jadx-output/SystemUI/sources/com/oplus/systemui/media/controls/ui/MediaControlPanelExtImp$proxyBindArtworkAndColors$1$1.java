package com.oplus.systemui.media.controls.ui;

import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.widget.ImageView;
import com.android.systemui.R;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class MediaControlPanelExtImp$proxyBindArtworkAndColors$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaData $data;
    final /* synthetic */ int $height;
    final /* synthetic */ int $reqId;
    final /* synthetic */ MediaControlPanel $this_apply;
    final /* synthetic */ int $traceCookie;
    final /* synthetic */ String $traceName;
    final /* synthetic */ int $width;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ MediaControlPanelExtImp this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.media.controls.ui.MediaControlPanelExtImp$proxyBindArtworkAndColors$1$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Drawable $artwork;
        final /* synthetic */ MediaData $data;
        final /* synthetic */ int $reqId;
        final /* synthetic */ Ref$ObjectRef<Drawable> $srcIcon;
        final /* synthetic */ MediaControlPanel $this_apply;
        final /* synthetic */ int $traceCookie;
        final /* synthetic */ String $traceName;
        int label;
        final /* synthetic */ MediaControlPanelExtImp this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, MediaControlPanel mediaControlPanel, String str, int i2, Drawable drawable, MediaControlPanelExtImp mediaControlPanelExtImp, MediaData mediaData, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
            super(2, continuation);
            this.$reqId = i;
            this.$this_apply = mediaControlPanel;
            this.$traceName = str;
            this.$traceCookie = i2;
            this.$artwork = drawable;
            this.this$0 = mediaControlPanelExtImp;
            this.$data = mediaData;
            this.$srcIcon = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$reqId, this.$this_apply, this.$traceName, this.$traceCookie, this.$artwork, this.this$0, this.$data, this.$srcIcon, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            int i = this.$reqId;
            MediaControlPanel mediaControlPanel = this.$this_apply;
            if (i < mediaControlPanel.mArtworkBoundId) {
                Trace.endAsyncSection(this.$traceName, this.$traceCookie);
                return Unit.INSTANCE;
            }
            mediaControlPanel.mArtworkBoundId = i;
            ImageView albumView = mediaControlPanel.mMediaViewHolder.getAlbumView();
            albumView.setPadding(0, 0, 0, 0);
            albumView.setImageDrawable(this.$artwork);
            albumView.setContentDescription(MediaControlPanelExtImp.access$getContentDescriptionByMediaData(this.this$0, this.$this_apply.mContext, this.$data));
            ImageView appIcon = this.$this_apply.mMediaViewHolder.getAppIcon();
            appIcon.clearColorFilter();
            if (this.$srcIcon.element != null) {
                appIcon.setPadding(0, 0, 0, 0);
                appIcon.setImageDrawable(this.$srcIcon.element);
                appIcon.setContentDescription(MediaControlPanelExtImp.access$getContentDescriptionByMediaData(this.this$0, this.$this_apply.mContext, this.$data));
            } else {
                appIcon.setImageResource(R.drawable.ic_music_note);
            }
            Trace.endAsyncSection(this.$traceName, this.$traceCookie);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaControlPanelExtImp$proxyBindArtworkAndColors$1$1(MediaData mediaData, MediaControlPanel mediaControlPanel, int i, int i2, int i3, String str, int i4, MediaControlPanelExtImp mediaControlPanelExtImp, Continuation continuation) {
        super(2, continuation);
        this.$data = mediaData;
        this.$this_apply = mediaControlPanel;
        this.$width = i;
        this.$height = i2;
        this.$reqId = i3;
        this.$traceName = str;
        this.$traceCookie = i4;
        this.this$0 = mediaControlPanelExtImp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaControlPanelExtImp$proxyBindArtworkAndColors$1$1(this.$data, this.$this_apply, this.$width, this.$height, this.$reqId, this.$traceName, this.$traceCookie, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaControlPanelExtImp$proxyBindArtworkAndColors$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ee, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r10, r20) != r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.controls.ui.MediaControlPanelExtImp$proxyBindArtworkAndColors$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

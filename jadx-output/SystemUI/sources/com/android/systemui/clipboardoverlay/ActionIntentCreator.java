package com.android.systemui.clipboardoverlay;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.android.systemui.R;
import com.android.systemui.settings.UserTracker;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActionIntentCreator implements IntentCreator {
    public static final Companion Companion = new Companion();
    private static final String EDIT_SOURCE_CLIPBOARD = "clipboard";
    private static final String EXTRA_EDIT_SOURCE = "edit_source";
    private static final String REMOTE_COPY_ACTION = "android.intent.action.REMOTE_COPY";
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private final PackageManager packageManager;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.clipboardoverlay.ActionIntentCreator$getImageEditIntent$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionIntentCreator.this.getImageEditIntent(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.clipboardoverlay.ActionIntentCreator$getImageEditIntentAsync$1, reason: invalid class name and case insensitive filesystem */
    final class C12561 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer<Intent> $outputConsumer;
        final /* synthetic */ Uri $uri;
        Object L$0;
        int label;
        final /* synthetic */ ActionIntentCreator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12561(Consumer consumer, ActionIntentCreator actionIntentCreator, Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$outputConsumer = consumer;
            this.this$0 = actionIntentCreator;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C12561(this.$outputConsumer, this.this$0, this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C12561) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Consumer consumer;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Consumer<Intent> consumer2 = this.$outputConsumer;
                ActionIntentCreator actionIntentCreator = this.this$0;
                Uri uri = this.$uri;
                this.L$0 = consumer2;
                this.label = 1;
                Object imageEditIntent = actionIntentCreator.getImageEditIntent(uri, this);
                if (imageEditIntent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = imageEditIntent;
                consumer = consumer2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                consumer = (Consumer) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            consumer.accept(obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.clipboardoverlay.ActionIntentCreator$preferredEditor$1, reason: invalid class name and case insensitive filesystem */
    final class C12571 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C12571(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionIntentCreator.this.preferredEditor(this);
        }
    }

    public ActionIntentCreator(Context context, PackageManager packageManager, UserTracker userTracker, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.packageManager = packageManager;
        this.userTracker = userTracker;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getImageEditIntent(android.net.Uri r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.clipboardoverlay.ActionIntentCreator.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.clipboardoverlay.ActionIntentCreator$getImageEditIntent$1 r0 = (com.android.systemui.clipboardoverlay.ActionIntentCreator.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.clipboardoverlay.ActionIntentCreator$getImageEditIntent$1 r0 = new com.android.systemui.clipboardoverlay.ActionIntentCreator$getImageEditIntent$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 != r4) goto L3a
            java.lang.Object r6 = r0.L$3
            android.content.Intent r6 = (android.content.Intent) r6
            java.lang.Object r1 = r0.L$2
            android.content.Intent r1 = (android.content.Intent) r1
            java.lang.Object r2 = r0.L$1
            android.content.Intent r2 = (android.content.Intent) r2
            java.lang.Object r0 = r0.L$0
            android.net.Uri r0 = (android.net.Uri) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L63
        L3a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            android.content.Intent r7 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.EDIT"
            r7.<init>(r2)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r7
            r0.L$3 = r7
            r2 = 0
            r0.I$0 = r2
            r0.label = r4
            java.lang.Object r0 = r5.preferredEditor(r0)
            if (r0 != r1) goto L5e
            return r1
        L5e:
            r1 = r7
            r2 = r1
            r7 = r0
            r0 = r6
            r6 = r2
        L63:
            android.content.ComponentName r7 = (android.content.ComponentName) r7
            if (r7 != 0) goto L8b
            android.content.Context r5 = r5.context     // Catch: java.lang.Throwable -> L79
            r7 = 2131952729(0x7f130459, float:1.9541909E38)
            java.lang.String r5 = r5.getString(r7)     // Catch: java.lang.Throwable -> L79
            android.content.ComponentName r5 = android.content.ComponentName.unflattenFromString(r5)     // Catch: java.lang.Throwable -> L79
            java.lang.Object r5 = kotlin.Result.m10817constructorimpl(r5)     // Catch: java.lang.Throwable -> L79
            goto L82
        L79:
            r5 = move-exception
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m10817constructorimpl(r5)
        L82:
            boolean r7 = r5 instanceof kotlin.Result.Failure
            if (r7 == 0) goto L87
            goto L88
        L87:
            r3 = r5
        L88:
            r7 = r3
            android.content.ComponentName r7 = (android.content.ComponentName) r7
        L8b:
            r6.setComponent(r7)
            java.lang.String r5 = "image/*"
            r1.setDataAndType(r0, r5)
            r1.addFlags(r4)
            r5 = 268468224(0x10008000, float:2.5342157E-29)
            r1.addFlags(r5)
            java.lang.String r5 = "edit_source"
            java.lang.String r6 = "clipboard"
            r1.putExtra(r5, r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.clipboardoverlay.ActionIntentCreator.getImageEditIntent(android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.clipboardoverlay.IntentCreator
    public void getImageEditIntentAsync(Uri uri, Context context, Consumer<Intent> consumer) {
        BuildersKt.launch$default(this.applicationScope, null, null, new C12561(consumer, this, uri, null), 3);
    }

    @Override // com.android.systemui.clipboardoverlay.IntentCreator
    public Intent getRemoteCopyIntent(ClipData clipData, Context context) {
        String string = context.getString(R.string.config_remoteCopyPackage);
        Intent intent = new Intent(REMOTE_COPY_ACTION);
        if (!TextUtils.isEmpty(string)) {
            intent.setComponent(ComponentName.unflattenFromString(string));
        }
        intent.setClipData(clipData);
        intent.addFlags(1);
        intent.addFlags(268468224);
        return intent;
    }

    @Override // com.android.systemui.clipboardoverlay.IntentCreator
    public Intent getShareIntent(ClipData clipData, Context context) {
        Intent intent = new Intent("android.intent.action.SEND");
        Uri uri = clipData.getItemAt(0).getUri();
        if (uri != null) {
            intent.setType(clipData.getDescription().getMimeType(0));
            intent.setClipData(new ClipData(new ClipDescription("content", new String[]{clipData.getDescription().getMimeType(0)}), new ClipData.Item(uri)));
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.addFlags(1);
        } else {
            intent.putExtra("android.intent.extra.TEXT", clipData.getItemAt(0).coerceToText(context).toString());
            intent.setType("text/plain");
        }
        return Intent.createChooser(intent, null).addFlags(268468224).addFlags(1);
    }

    @Override // com.android.systemui.clipboardoverlay.IntentCreator
    public Intent getTextEditorIntent(Context context) {
        if (context == null) {
            return null;
        }
        Intent ediTextActivity = ClipboardOverlayUtils.getClipboardOverlayControllerEx().getEdiTextActivity(context);
        ediTextActivity.addFlags(268468224);
        return ediTextActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object preferredEditor(kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.clipboardoverlay.ActionIntentCreator.C12571
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.clipboardoverlay.ActionIntentCreator$preferredEditor$1 r0 = (com.android.systemui.clipboardoverlay.ActionIntentCreator.C12571) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.clipboardoverlay.ActionIntentCreator$preferredEditor$1 r0 = new com.android.systemui.clipboardoverlay.ActionIntentCreator$preferredEditor$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$1
            android.content.ComponentName r6 = (android.content.ComponentName) r6
            java.lang.Object r0 = r0.L$0
            com.android.systemui.clipboardoverlay.ActionIntentCreator r0 = (com.android.systemui.clipboardoverlay.ActionIntentCreator) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L36
            goto L73
        L36:
            r6 = move-exception
            goto L7d
        L38:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r4
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            android.content.Context r7 = r6.context     // Catch: java.lang.Throwable -> L36
            r2 = 2131952713(0x7f130449, float:1.9541877E38)
            java.lang.String r7 = r7.getString(r2)     // Catch: java.lang.Throwable -> L36
            android.content.ComponentName r2 = android.content.ComponentName.unflattenFromString(r7)     // Catch: java.lang.Throwable -> L36
            if (r2 != 0) goto L51
            goto L7c
        L51:
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Throwable -> L36
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L36
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L36
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> L36
            r0.L$2 = r7     // Catch: java.lang.Throwable -> L36
            r7 = 0
            r0.I$0 = r7     // Catch: java.lang.Throwable -> L36
            r0.label = r3     // Catch: java.lang.Throwable -> L36
            kotlinx.coroutines.CoroutineDispatcher r7 = r6.backgroundDispatcher     // Catch: java.lang.Throwable -> L36
            com.android.systemui.clipboardoverlay.ActionIntentCreator$isComponentAvailable$2 r3 = new com.android.systemui.clipboardoverlay.ActionIntentCreator$isComponentAvailable$2     // Catch: java.lang.Throwable -> L36
            r3.<init>(r6, r2, r4)     // Catch: java.lang.Throwable -> L36
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r3, r0)     // Catch: java.lang.Throwable -> L36
            if (r7 != r1) goto L72
            return r1
        L72:
            r6 = r2
        L73:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L36
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r7 == 0) goto L7c
            return r6
        L7c:
            return r4
        L7d:
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m10817constructorimpl(r6)
            boolean r7 = r6 instanceof kotlin.Result.Failure
            if (r7 == 0) goto L8a
            goto L8b
        L8a:
            r4 = r6
        L8b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.clipboardoverlay.ActionIntentCreator.preferredEditor(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}

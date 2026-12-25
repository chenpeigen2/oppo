package com.android.systemui.screenshot;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.UserHandle;
import com.android.systemui.screencapture.record.largescreen.data.repository.ParentUriRepository;
import com.android.systemui.screenshot.scroll.LongScreenshotActivity;
import com.oplus.transition.OplusAnimationController;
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
public final class ActionIntentCreator {
    public static final Companion Companion = new Companion();
    private static final String EDIT_SOURCE_SCREENSHOT = "screenshot";
    private static final String EXTRA_EDIT_SOURCE = "edit_source";
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;
    private final PackageManager packageManager;
    private final ParentUriRepository parentUriRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ActionIntentCreator$createEdit$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Consumer<Intent> $consumer;
        final /* synthetic */ Uri $rawUri;
        Object L$0;
        int label;
        final /* synthetic */ ActionIntentCreator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Consumer consumer, ActionIntentCreator actionIntentCreator, Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$consumer = consumer;
            this.this$0 = actionIntentCreator;
            this.$rawUri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$consumer, this.this$0, this.$rawUri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Consumer consumer;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Consumer<Intent> consumer2 = this.$consumer;
                ActionIntentCreator actionIntentCreator = this.this$0;
                Uri uri = this.$rawUri;
                this.L$0 = consumer2;
                this.label = 1;
                Object objCreateEdit = actionIntentCreator.createEdit(uri, this);
                if (objCreateEdit == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objCreateEdit;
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
    /* renamed from: com.android.systemui.screenshot.ActionIntentCreator$createEdit$2, reason: invalid class name */
    final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionIntentCreator.this.createEdit((Uri) null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ActionIntentCreator$createOpenInFiles$1, reason: invalid class name and case insensitive filesystem */
    final class C15601 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C15601(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionIntentCreator.this.createOpenInFiles(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ActionIntentCreator$preferredEditor$1, reason: invalid class name and case insensitive filesystem */
    final class C15611 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C15611(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionIntentCreator.this.preferredEditor(this);
        }
    }

    public ActionIntentCreator(Context context, PackageManager packageManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ParentUriRepository parentUriRepository) {
        this.context = context;
        this.packageManager = packageManager;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.parentUriRepository = parentUriRepository;
    }

    public static Intent createShare(Uri uri, String str, String str2) {
        Uri uriWithoutUserId = ContentProvider.getUriWithoutUserId(uri);
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setDataAndType(uriWithoutUserId, "image/png");
        intent.putExtra("android.intent.extra.STREAM", uriWithoutUserId);
        intent.setClipData(new ClipData(new ClipDescription("content", new String[]{"text/plain"}), new ClipData.Item(uriWithoutUserId)));
        if (str != null) {
            intent.putExtra("android.intent.extra.SUBJECT", str);
        }
        if (str2 != null) {
            intent.putExtra("android.intent.extra.TEXT", str2);
        }
        intent.addFlags(1);
        intent.addFlags(2);
        return Intent.createChooser(intent, null).addFlags(32768).addFlags(268435456).addFlags(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createEdit(android.net.Uri r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.screenshot.ActionIntentCreator.AnonymousClass2
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.screenshot.ActionIntentCreator$createEdit$2 r0 = (com.android.systemui.screenshot.ActionIntentCreator.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.ActionIntentCreator$createEdit$2 r0 = new com.android.systemui.screenshot.ActionIntentCreator$createEdit$2
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 != r4) goto L3a
            java.lang.Object r7 = r0.L$3
            android.content.Intent r7 = (android.content.Intent) r7
            java.lang.Object r1 = r0.L$2
            android.content.Intent r1 = (android.content.Intent) r1
            java.lang.Object r2 = r0.L$1
            android.net.Uri r2 = (android.net.Uri) r2
            java.lang.Object r0 = r0.L$0
            android.net.Uri r0 = (android.net.Uri) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L3a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            android.net.Uri r2 = android.content.ContentProvider.getUriWithoutUserId(r7)
            android.content.Intent r8 = new android.content.Intent
            java.lang.String r5 = "android.intent.action.EDIT"
            r8.<init>(r5)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.L$1 = r2
            r0.L$2 = r8
            r0.L$3 = r8
            r0.label = r4
            java.lang.Object r7 = r6.preferredEditor(r0)
            if (r7 != r1) goto L63
            return r1
        L63:
            r1 = r8
            r8 = r7
            r7 = r1
        L66:
            android.content.ComponentName r8 = (android.content.ComponentName) r8
            if (r8 != 0) goto L8e
            android.content.Context r6 = r6.context     // Catch: java.lang.Throwable -> L7c
            r8 = 2131952729(0x7f130459, float:1.9541909E38)
            java.lang.String r6 = r6.getString(r8)     // Catch: java.lang.Throwable -> L7c
            android.content.ComponentName r6 = android.content.ComponentName.unflattenFromString(r6)     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r6 = kotlin.Result.m10817constructorimpl(r6)     // Catch: java.lang.Throwable -> L7c
            goto L85
        L7c:
            r6 = move-exception
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m10817constructorimpl(r6)
        L85:
            boolean r8 = r6 instanceof kotlin.Result.Failure
            if (r8 == 0) goto L8a
            goto L8b
        L8a:
            r3 = r6
        L8b:
            r8 = r3
            android.content.ComponentName r8 = (android.content.ComponentName) r8
        L8e:
            r7.setComponent(r8)
            java.lang.String r6 = "image/png"
            android.content.Intent r6 = r1.setDataAndType(r2, r6)
            java.lang.String r7 = "edit_source"
            java.lang.String r8 = "screenshot"
            android.content.Intent r6 = r6.putExtra(r7, r8)
            android.content.Intent r6 = r6.addFlags(r4)
            r7 = 2
            android.content.Intent r6 = r6.addFlags(r7)
            r7 = 268435456(0x10000000, float:2.524355E-29)
            android.content.Intent r6 = r6.addFlags(r7)
            r7 = 32768(0x8000, float:4.5918E-41)
            android.content.Intent r6 = r6.addFlags(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ActionIntentCreator.createEdit(android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Intent createLongScreenshotIntent(UserHandle userHandle, Uri uri) {
        return new Intent(this.context, (Class<?>) LongScreenshotActivity.class).putExtra("screenshot-userhandle", userHandle).putExtra("original-screenshot", uri).addFlags(268435456).addFlags(67108864).addFlags(OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createOpenInFiles(android.net.Uri r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.screenshot.ActionIntentCreator.C15601
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screenshot.ActionIntentCreator$createOpenInFiles$1 r0 = (com.android.systemui.screenshot.ActionIntentCreator.C15601) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.ActionIntentCreator$createOpenInFiles$1 r0 = new com.android.systemui.screenshot.ActionIntentCreator$createOpenInFiles$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r5 = r0.L$0
            android.net.Uri r5 = (android.net.Uri) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L48
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.screencapture.record.largescreen.data.repository.ParentUriRepository r5 = r5.parentUriRepository
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r7 = r5.getParentDirectoryUri(r6, r0)
            if (r7 != r1) goto L48
            return r1
        L48:
            android.net.Uri r7 = (android.net.Uri) r7
            if (r7 == 0) goto L6c
            android.content.Intent r5 = new android.content.Intent
            java.lang.String r6 = "android.intent.action.VIEW"
            r5.<init>(r6)
            java.lang.String r6 = "vnd.android.document/directory"
            android.content.Intent r5 = r5.setDataAndType(r7, r6)
            android.content.Intent r5 = r5.addFlags(r4)
            r6 = 268435456(0x10000000, float:2.524355E-29)
            android.content.Intent r5 = r5.addFlags(r6)
            r6 = 32768(0x8000, float:4.5918E-41)
            android.content.Intent r5 = r5.addFlags(r6)
            return r5
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ActionIntentCreator.createOpenInFiles(android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Intent createShareWithSubject(Uri uri, String str) {
        return createShare(uri, str, null);
    }

    public final Intent createShareWithText(Uri uri, String str) {
        return createShare(uri, null, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object preferredEditor(kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.screenshot.ActionIntentCreator.C15611
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screenshot.ActionIntentCreator$preferredEditor$1 r0 = (com.android.systemui.screenshot.ActionIntentCreator.C15611) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.ActionIntentCreator$preferredEditor$1 r0 = new com.android.systemui.screenshot.ActionIntentCreator$preferredEditor$1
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
            com.android.systemui.screenshot.ActionIntentCreator r0 = (com.android.systemui.screenshot.ActionIntentCreator) r0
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
            com.android.systemui.screenshot.ActionIntentCreator$isComponentAvailable$2 r3 = new com.android.systemui.screenshot.ActionIntentCreator$isComponentAvailable$2     // Catch: java.lang.Throwable -> L36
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ActionIntentCreator.preferredEditor(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Intent createShare(Uri uri) {
        return createShare(uri, null, null);
    }

    public final void createEdit(Uri uri, Consumer<Intent> consumer) {
        BuildersKt.launch$default(this.applicationScope, null, null, new AnonymousClass1(consumer, this, uri, null), 3);
    }
}

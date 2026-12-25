package com.android.systemui.shared.customization.data.content;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.shared.customization.data.content.CustomizationProviderClient;
import com.android.systemui.shared.customization.data.content.CustomizationProviderContract;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import java.lang.invoke.VarHandle;
import java.net.URISyntaxException;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomizationProviderClientImpl implements CustomizationProviderClient {
    public static final Companion Companion = new Companion();
    private static final String SYSTEM_UI_PACKAGE_NAME = "com.android.systemui";
    private static final String TAG = "CustomizationProviderClient";
    private final CoroutineDispatcher backgroundDispatcher;
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$deleteAllSelections$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $slotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation continuation) {
            super(2, continuation);
            this.$slotId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new AnonymousClass2(this.$slotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(CustomizationProviderClientImpl.this.context.getContentResolver().delete(CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.INSTANCE.getURI(), "slot_id", new String[]{this.$slotId}));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$deleteSelection$2, reason: invalid class name and case insensitive filesystem */
    final class C16052 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $affordanceId;
        final /* synthetic */ String $slotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16052(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$slotId = str;
            this.$affordanceId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new C16052(this.$slotId, this.$affordanceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16052) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxInt(CustomizationProviderClientImpl.this.context.getContentResolver().delete(CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.INSTANCE.getURI(), "slot_id = ? AND affordance_id = ?", new String[]{this.$slotId, this.$affordanceId}));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$getAffordanceIcon$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomizationProviderClientImpl.this.getAffordanceIcon(0, 0, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$getAffordanceIcon$2, reason: invalid class name and case insensitive filesystem */
    final class C16062 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $iconResourceId;
        final /* synthetic */ int $tintColor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16062(int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$iconResourceId = i;
            this.$tintColor = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new C16062(this.$iconResourceId, this.$tintColor, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16062) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Drawable drawable = CustomizationProviderClientImpl.this.context.getPackageManager().getResourcesForApplication("com.android.systemui").getDrawable(this.$iconResourceId, CustomizationProviderClientImpl.this.context.getTheme());
            drawable.setTint(this.$tintColor);
            return drawable;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$insertSelection$2, reason: invalid class name and case insensitive filesystem */
    final class C16072 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $affordanceId;
        final /* synthetic */ String $slotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16072(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$slotId = str;
            this.$affordanceId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new C16072(this.$slotId, this.$affordanceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16072) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            ContentResolver contentResolver = CustomizationProviderClientImpl.this.context.getContentResolver();
            Uri uri = CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.INSTANCE.getURI();
            ContentValues contentValues = new ContentValues();
            String str = this.$slotId;
            String str2 = this.$affordanceId;
            contentValues.put("slot_id", str);
            contentValues.put("affordance_id", str2);
            return contentResolver.insert(uri, contentValues);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$observeUri$1, reason: invalid class name and case insensitive filesystem */
    final class C16081 extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $uri;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16081(Uri uri, Continuation continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C16081 c16081 = CustomizationProviderClientImpl.this.new C16081(this.$uri, continuation);
            c16081.L$0 = obj;
            return c16081;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16081) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v1, types: [android.database.ContentObserver, com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$observeUri$1$observer$1, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ?? r6 = new ContentObserver() { // from class: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$observeUri$1$observer$1
                    {
                        super(null);
                    }

                    @Override // android.database.ContentObserver
                    public final void onChange(boolean z) {
                        producerScope.mo11133trySendJP2dKIU(Unit.INSTANCE);
                    }
                };
                CustomizationProviderClientImpl.this.context.getContentResolver().registerContentObserver(this.$uri, true, r6);
                CustomizationProviderClientImpl customizationProviderClientImpl = CustomizationProviderClientImpl.this;
                CustomizationProviderClientImpl$observeUri$1$$ExternalSyntheticLambda0 customizationProviderClientImpl$observeUri$1$$ExternalSyntheticLambda0 = new CustomizationProviderClientImpl$observeUri$1$$ExternalSyntheticLambda0();
                customizationProviderClientImpl$observeUri$1$$ExternalSyntheticLambda0.f$0 = customizationProviderClientImpl;
                customizationProviderClientImpl$observeUri$1$$ExternalSyntheticLambda0.f$1 = r6;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(r6);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, customizationProviderClientImpl$observeUri$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$observeUri$2, reason: invalid class name and case insensitive filesystem */
    final class C16092 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C16092 c16092 = new C16092(2, continuation);
            c16092.L$0 = obj;
            return c16092;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16092) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Unit unit = Unit.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(unit, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryAffordances$1, reason: invalid class name and case insensitive filesystem */
    final class C16101 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C16101(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomizationProviderClientImpl.this.queryAffordances(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryAffordances$2, reason: invalid class name and case insensitive filesystem */
    final class C16112 extends SuspendLambda implements Function2 {
        int label;

        public C16112(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new C16112(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16112) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Cursor cursorQuery = CustomizationProviderClientImpl.this.context.getContentResolver().query(CustomizationProviderContract.LockScreenQuickAffordances.AffordanceTable.INSTANCE.getURI(), null, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            CustomizationProviderClientImpl customizationProviderClientImpl = CustomizationProviderClientImpl.this;
            try {
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                int columnIndex = cursorQuery.getColumnIndex(PictorialAppInfo.ID);
                int columnIndex2 = cursorQuery.getColumnIndex(EarphoneController.COLUMN_NAME);
                int columnIndex3 = cursorQuery.getColumnIndex("icon");
                int columnIndex4 = cursorQuery.getColumnIndex("is_enabled");
                int columnIndex5 = cursorQuery.getColumnIndex("enablement_explanation");
                int columnIndex6 = cursorQuery.getColumnIndex("enablement_action_text");
                int columnIndex7 = cursorQuery.getColumnIndex("enablement_action_intent");
                int columnIndex8 = cursorQuery.getColumnIndex("configure_intent");
                if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1 && columnIndex5 != -1 && columnIndex6 != -1 && columnIndex7 != -1 && columnIndex8 != -1) {
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndex);
                        string.getClass();
                        String string2 = cursorQuery.getString(columnIndex2);
                        int i = cursorQuery.getInt(columnIndex3);
                        boolean z = cursorQuery.getInt(columnIndex4) == 1;
                        String string3 = cursorQuery.getString(columnIndex5);
                        String string4 = cursorQuery.getString(columnIndex6);
                        String string5 = cursorQuery.getString(columnIndex7);
                        Intent intentAccess$toIntent = string5 != null ? CustomizationProviderClientImpl.access$toIntent(customizationProviderClientImpl, string5, string) : null;
                        String string6 = cursorQuery.getString(columnIndex8);
                        listCreateListBuilder.add(new CustomizationProviderClient.Affordance(string, string2, i, z, string3, string4, intentAccess$toIntent, string6 != null ? CustomizationProviderClientImpl.access$toIntent(customizationProviderClientImpl, string6, string) : null));
                    }
                }
                List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                CloseableKt.closeFinally(cursorQuery, null);
                return listBuild;
            } finally {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryFlags$1, reason: invalid class name and case insensitive filesystem */
    final class C16121 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C16121(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomizationProviderClientImpl.this.queryFlags(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryFlags$2, reason: invalid class name and case insensitive filesystem */
    final class C16132 extends SuspendLambda implements Function2 {
        int label;

        public C16132(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new C16132(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16132) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Cursor cursorQuery = CustomizationProviderClientImpl.this.context.getContentResolver().query(CustomizationProviderContract.FlagsTable.INSTANCE.getURI(), null, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                int columnIndex = cursorQuery.getColumnIndex(EarphoneController.COLUMN_NAME);
                int columnIndex2 = cursorQuery.getColumnIndex("value");
                if (columnIndex != -1 && columnIndex2 != -1) {
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndex);
                        boolean z = true;
                        if (cursorQuery.getInt(columnIndex2) != 1) {
                            z = false;
                        }
                        listCreateListBuilder.add(new CustomizationProviderClient.Flag(string, z));
                    }
                }
                List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                CloseableKt.closeFinally(cursorQuery, null);
                return listBuild;
            } finally {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryRuntimeValues$2, reason: invalid class name and case insensitive filesystem */
    final class C16142 extends SuspendLambda implements Function2 {
        int label;

        public C16142(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new C16142(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16142) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Bundle bundle = new Bundle();
            Cursor cursorQuery = CustomizationProviderClientImpl.this.context.getContentResolver().query(CustomizationProviderContract.RuntimeValuesTable.INSTANCE.getURI(), null, null, null, null);
            if (cursorQuery == null) {
                return bundle;
            }
            try {
                int columnIndex = cursorQuery.getColumnIndex(EarphoneController.COLUMN_NAME);
                int columnIndex2 = cursorQuery.getColumnIndex("value");
                if (columnIndex >= 0 && columnIndex2 >= 0) {
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndex);
                        if (Intrinsics.areEqual(string, CustomizationProviderContract.RuntimeValuesTable.KEY_IS_SHADE_LAYOUT_WIDE)) {
                            boolean z = true;
                            if (cursorQuery.getInt(columnIndex2) != 1) {
                                z = false;
                            }
                            bundle.putBoolean(string, z);
                        } else if (Intrinsics.areEqual(string, CustomizationProviderContract.RuntimeValuesTable.KEY_UDFPS_LOCATION)) {
                            bundle.putString(string, cursorQuery.getString(columnIndex2));
                        }
                    }
                }
                CloseableKt.closeFinally(cursorQuery, null);
                return bundle;
            } finally {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$1, reason: invalid class name and case insensitive filesystem */
    final class C16151 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C16151(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomizationProviderClientImpl.this.querySelections(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$2, reason: invalid class name and case insensitive filesystem */
    final class C16162 extends SuspendLambda implements Function2 {
        int label;

        public C16162(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new C16162(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16162) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Cursor cursorQuery = CustomizationProviderClientImpl.this.context.getContentResolver().query(CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.INSTANCE.getURI(), null, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                int columnIndex = cursorQuery.getColumnIndex("slot_id");
                int columnIndex2 = cursorQuery.getColumnIndex("affordance_id");
                int columnIndex3 = cursorQuery.getColumnIndex("affordance_name");
                if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                    while (cursorQuery.moveToNext()) {
                        listCreateListBuilder.add(new CustomizationProviderClient.Selection(cursorQuery.getString(columnIndex), cursorQuery.getString(columnIndex2), cursorQuery.getString(columnIndex3)));
                    }
                }
                List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                CloseableKt.closeFinally(cursorQuery, null);
                return listBuild;
            } finally {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySlots$1, reason: invalid class name and case insensitive filesystem */
    final class C16171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C16171(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CustomizationProviderClientImpl.this.querySlots(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySlots$2, reason: invalid class name and case insensitive filesystem */
    final class C16182 extends SuspendLambda implements Function2 {
        int label;

        public C16182(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CustomizationProviderClientImpl.this.new C16182(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16182) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Cursor cursorQuery = CustomizationProviderClientImpl.this.context.getContentResolver().query(CustomizationProviderContract.LockScreenQuickAffordances.SlotTable.INSTANCE.getURI(), null, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
                int columnIndex = cursorQuery.getColumnIndex(PictorialAppInfo.ID);
                int columnIndex2 = cursorQuery.getColumnIndex("capacity");
                if (columnIndex != -1 && columnIndex2 != -1) {
                    while (cursorQuery.moveToNext()) {
                        listCreateListBuilder.add(new CustomizationProviderClient.Slot(cursorQuery.getString(columnIndex), cursorQuery.getInt(columnIndex2)));
                    }
                }
                List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
                CloseableKt.closeFinally(cursorQuery, null);
                return listBuild;
            } finally {
            }
        }
    }

    public CustomizationProviderClientImpl(Context context, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.backgroundDispatcher = coroutineDispatcher;
    }

    public static final Intent access$toIntent(CustomizationProviderClientImpl customizationProviderClientImpl, String str, String str2) {
        customizationProviderClientImpl.getClass();
        try {
            return Intent.parseUri(str, 1);
        } catch (URISyntaxException unused) {
            ConstraintSet$$ExternalSyntheticOutline0.m("Cannot parse Uri into Intent for affordance with ID \"", str2, "\"!", TAG);
            return null;
        }
    }

    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    public Object deleteAllSelections(String str, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(str, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    public Object deleteSelection(String str, String str2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C16052(str, str2, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    @android.annotation.SuppressLint({"UseCompatLoadingForDrawables"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getAffordanceIcon(int r6, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$getAffordanceIcon$1 r0 = (com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$getAffordanceIcon$1 r0 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$getAffordanceIcon$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CoroutineDispatcher r8 = r5.backgroundDispatcher
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$getAffordanceIcon$2 r2 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$getAffordanceIcon$2
            r2.<init>(r6, r7, r3)
            r0.I$0 = r6
            r0.I$1 = r7
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r5 != r1) goto L47
            return r1
        L47:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.getAffordanceIcon(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    public Object insertSelection(String str, String str2, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C16072(str, str2, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    public Flow observeAffordances() {
        Flow flowObserveUri = observeUri(CustomizationProviderContract.LockScreenQuickAffordances.AffordanceTable.INSTANCE.getURI());
        CustomizationProviderClientImpl$observeFlags$$inlined$map$1 customizationProviderClientImpl$observeFlags$$inlined$map$1 = new CustomizationProviderClientImpl$observeFlags$$inlined$map$1(1);
        customizationProviderClientImpl$observeFlags$$inlined$map$1.$this_unsafeTransform$inlined = flowObserveUri;
        customizationProviderClientImpl$observeFlags$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return customizationProviderClientImpl$observeFlags$$inlined$map$1;
    }

    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    public Flow observeFlags() {
        Flow flowObserveUri = observeUri(CustomizationProviderContract.FlagsTable.INSTANCE.getURI());
        CustomizationProviderClientImpl$observeFlags$$inlined$map$1 customizationProviderClientImpl$observeFlags$$inlined$map$1 = new CustomizationProviderClientImpl$observeFlags$$inlined$map$1(0);
        customizationProviderClientImpl$observeFlags$$inlined$map$1.$this_unsafeTransform$inlined = flowObserveUri;
        customizationProviderClientImpl$observeFlags$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return customizationProviderClientImpl$observeFlags$$inlined$map$1;
    }

    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    public Flow observeSelections() {
        Flow flowObserveUri = observeUri(CustomizationProviderContract.LockScreenQuickAffordances.SelectionTable.INSTANCE.getURI());
        CustomizationProviderClientImpl$observeFlags$$inlined$map$1 customizationProviderClientImpl$observeFlags$$inlined$map$1 = new CustomizationProviderClientImpl$observeFlags$$inlined$map$1(2);
        customizationProviderClientImpl$observeFlags$$inlined$map$1.$this_unsafeTransform$inlined = flowObserveUri;
        customizationProviderClientImpl$observeFlags$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return customizationProviderClientImpl$observeFlags$$inlined$map$1;
    }

    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    public Flow observeSlots() {
        Flow flowObserveUri = observeUri(CustomizationProviderContract.LockScreenQuickAffordances.SlotTable.INSTANCE.getURI());
        CustomizationProviderClientImpl$observeFlags$$inlined$map$1 customizationProviderClientImpl$observeFlags$$inlined$map$1 = new CustomizationProviderClientImpl$observeFlags$$inlined$map$1(3);
        customizationProviderClientImpl$observeFlags$$inlined$map$1.$this_unsafeTransform$inlined = flowObserveUri;
        customizationProviderClientImpl$observeFlags$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return customizationProviderClientImpl$observeFlags$$inlined$map$1;
    }

    public final Flow observeUri(Uri uri) {
        return FlowKt.flowOn(FlowKt.onStart(FlowKt.callbackFlow(new C16081(uri, null)), new C16092(2, null)), this.backgroundDispatcher);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object queryAffordances(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.C16101
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryAffordances$1 r0 = (com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.C16101) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryAffordances$1 r0 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryAffordances$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = r5.backgroundDispatcher
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryAffordances$2 r2 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryAffordances$2
            r2.<init>(r3)
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.util.List r6 = (java.util.List) r6
            if (r6 != 0) goto L4c
            java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            return r5
        L4c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.queryAffordances(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object queryFlags(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.C16121
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryFlags$1 r0 = (com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.C16121) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryFlags$1 r0 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryFlags$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = r5.backgroundDispatcher
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryFlags$2 r2 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$queryFlags$2
            r2.<init>(r3)
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.util.List r6 = (java.util.List) r6
            if (r6 != 0) goto L4c
            java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            return r5
        L4c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.queryFlags(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    public Object queryRuntimeValues(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C16142(null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object querySelections(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.C16151
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$1 r0 = (com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.C16151) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$1 r0 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = r5.backgroundDispatcher
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$2 r2 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySelections$2
            r2.<init>(r3)
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.util.List r6 = (java.util.List) r6
            if (r6 != 0) goto L4c
            java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            return r5
        L4c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.querySelections(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.shared.customization.data.content.CustomizationProviderClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object querySlots(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.C16171
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySlots$1 r0 = (com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.C16171) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySlots$1 r0 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySlots$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = r5.backgroundDispatcher
            com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySlots$2 r2 = new com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$querySlots$2
            r2.<init>(r3)
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.util.List r6 = (java.util.List) r6
            if (r6 != 0) goto L4c
            java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            return r5
        L4c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl.querySlots(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

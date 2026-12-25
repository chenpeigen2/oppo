package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.Util;
import java.io.IOException;
import java.io.StringReader;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ExportAffordanceRusManager {
    public static final ExportAffordanceRusManager INSTANCE = new ExportAffordanceRusManager();
    private static final String RUS_TAG = "export_affordances_disable";
    public static final String SETTINGS_KEY = "export_affordances_disable";
    private static final String TAG = "ExportAffordanceRusManager";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.ExportAffordanceRusManager$disabledPackagesFlow$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v3, types: [android.database.ContentObserver, com.oplus.systemui.keyguard.data.quickaffordance.ExportAffordanceRusManager$disabledPackagesFlow$1$observer$1, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Handler handler = new Handler(this.$context.getMainLooper());
                final Context context = this.$context;
                ?? r2 = new ContentObserver(handler) { // from class: com.oplus.systemui.keyguard.data.quickaffordance.ExportAffordanceRusManager$disabledPackagesFlow$1$observer$1
                    @Override // android.database.ContentObserver
                    public final void onChange(boolean z) {
                        ChannelExt channelExt = ChannelExt.INSTANCE;
                        ProducerScope producerScope2 = producerScope;
                        ExportAffordanceRusManager exportAffordanceRusManager = ExportAffordanceRusManager.INSTANCE;
                        Context context2 = context;
                        exportAffordanceRusManager.getClass();
                        channelExt.trySendWithFailureLogging(producerScope2, ExportAffordanceRusManager.parsePackageList(Settings.Global.getString(context2.getContentResolver(), ExportAffordanceRusManager.SETTINGS_KEY)), "ExportAffordanceRusManager", "disabledPackagesFlow");
                    }
                };
                this.$context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("export_affordances_disable"), false, r2);
                ChannelExt channelExt = ChannelExt.INSTANCE;
                ExportAffordanceRusManager exportAffordanceRusManager = ExportAffordanceRusManager.INSTANCE;
                Context context2 = this.$context;
                exportAffordanceRusManager.getClass();
                channelExt.trySendWithFailureLogging(producerScope, ExportAffordanceRusManager.parsePackageList(Settings.Global.getString(context2.getContentResolver(), "export_affordances_disable")), ExportAffordanceRusManager.TAG, "initDisabledPackagesFlow");
                Context context3 = this.$context;
                ExportAffordanceRusManager$disabledPackagesFlow$1$$ExternalSyntheticLambda0 exportAffordanceRusManager$disabledPackagesFlow$1$$ExternalSyntheticLambda0 = new ExportAffordanceRusManager$disabledPackagesFlow$1$$ExternalSyntheticLambda0();
                exportAffordanceRusManager$disabledPackagesFlow$1$$ExternalSyntheticLambda0.f$0 = context3;
                exportAffordanceRusManager$disabledPackagesFlow$1$$ExternalSyntheticLambda0.f$1 = r2;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(r2);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, exportAffordanceRusManager$disabledPackagesFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public static Set parsePackageList(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return SetsKt__SetsKt.emptySet();
        }
        int i = 0;
        List<String> listSplit = new Regex("[,;\\s]+").split(str, 0);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit, 10));
        Iterator<T> it = listSplit.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt__StringsKt.trim((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList2);
    }

    public final Flow disabledPackagesFlow(Context context) {
        return FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(context, null)));
    }

    public final boolean isDisabled(Context context, String str) {
        return parsePackageList(Settings.Global.getString(context.getContentResolver(), "export_affordances_disable")).contains(str);
    }

    public final Set<String> parseDisabledPackages$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(String str) throws XmlPullParserException, IOException {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return SetsKt__SetsKt.emptySet();
        }
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (xmlPullParserNewPullParser.getEventType() != 1) {
                if (xmlPullParserNewPullParser.getEventType() == 2 && Intrinsics.areEqual(xmlPullParserNewPullParser.getName(), "export_affordances_disable")) {
                    String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "value");
                    if (attributeValue == null) {
                        attributeValue = xmlPullParserNewPullParser.nextText();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, parsePackageList(attributeValue));
                }
                xmlPullParserNewPullParser.next();
            }
            return linkedHashSet;
        } catch (Exception e) {
            LogUtil.e("Keyguard", TAG, "parseDisabledPackages failed", e);
            return SetsKt__SetsKt.emptySet();
        }
    }

    public final void update(Context context) throws XmlPullParserException, IOException {
        String str = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(Util.ROM_UPDATE_CONTENT_URI, new String[]{"xml"}, "filtername=\"sys_aod_prevent_burn_settings\"", null, null);
            if (cursorQuery != null) {
                try {
                    String string = !cursorQuery.moveToFirst() ? null : cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("xml"));
                    CloseableKt.closeFinally(cursorQuery, null);
                    str = string;
                } finally {
                }
            }
        } catch (Exception e) {
            LogUtil.e("Keyguard", TAG, "queryConfig failed", e);
        }
        if (str == null) {
            return;
        }
        Set<String> disabledPackages$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic = parseDisabledPackages$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(str);
        Settings.Global.putString(context.getContentResolver(), "export_affordances_disable", CollectionsKt___CollectionsKt.joinToString$default(disabledPackages$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic, ",", null, null, null, 62));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "ExportAffordanceRusManager-->".concat("update disabledPackages=" + disabledPackages$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic));
        }
    }
}

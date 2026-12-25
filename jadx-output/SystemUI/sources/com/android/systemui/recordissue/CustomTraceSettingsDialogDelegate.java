package com.android.systemui.recordissue;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.traceur.PresetTraceConfigs;
import com.android.traceur.TraceConfig;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTraceSettingsDialogDelegate implements SystemUIDialog.Delegate {
    private final TraceConfig.Builder builder;
    private final CustomTraceState customTraceState;
    private final SystemUIDialog.Factory factory;
    private final Runnable onSave;
    private final Set<String> tagTitles;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.recordissue.CustomTraceSettingsDialogDelegate$setupSingleChoiceText$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ int $alertTitleRes;
        public /* synthetic */ String[] $names;
        public /* synthetic */ Consumer $onChosen;
        public /* synthetic */ int $startingIndex;
        public /* synthetic */ TextView $this_setupSingleChoiceText;
        public /* synthetic */ List $values;
        public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Context context = this.$this_setupSingleChoiceText.getContext();
            int i = this.$alertTitleRes;
            String[] strArr = this.$names;
            int i2 = this.$startingIndex;
            TextView textView = this.$this_setupSingleChoiceText;
            Consumer consumer = this.$onChosen;
            List list = this.$values;
            AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.Theme_SystemUI_Dialog_Alert);
            builder.setTitle(i);
            CustomTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1 customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1 = new CustomTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1();
            customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1.$this_setupSingleChoiceText = textView;
            customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1.$alertTitleRes = i;
            customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1.$names = strArr;
            customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1.$onChosen = consumer;
            customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1.$values = list;
            VarHandle.storeStoreFence();
            builder.setSingleChoiceItems(strArr, i2, customTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1);
            AlertDialog alertDialogCreate = builder.create();
            SystemUIDialog.applyFlags(alertDialogCreate, true);
            alertDialogCreate.show();
        }
    }

    public static Unit $r8$lambda$XJJU3PSw3ZskKoSjSU2OD7WMrgg(CustomTraceSettingsDialogDelegate customTraceSettingsDialogDelegate, TextView textView, AlertDialog.Builder builder) {
        Set<String> tags = customTraceSettingsDialogDelegate.builder.tags;
        if (tags == null) {
            tags = PresetTraceConfigs.getDefaultConfig().getTags();
        }
        Set<String> set = customTraceSettingsDialogDelegate.tagTitles;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (String str : set) {
            linkedHashMap.put(str, Boolean.valueOf(tags.contains(StringsKt__StringsKt.substringBefore(str, IssueRecordingState.TAG_TITLE_DELIMITER, str))));
        }
        int i = 0;
        String[] strArr = (String[]) linkedHashMap.keySet().toArray(new String[0]);
        boolean[] booleanArray = CollectionsKt___CollectionsKt.toBooleanArray(linkedHashMap.values());
        Set setEntrySet = linkedHashMap.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (((Boolean) ((Map.Entry) obj).getValue()).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            String str2 = (String) ((Map.Entry) obj2).getKey();
            arrayList2.add(StringsKt__StringsKt.substringAfter(str2, IssueRecordingState.TAG_TITLE_DELIMITER, str2));
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList2);
        tags.getClass();
        Set mutableSet2 = CollectionsKt___CollectionsKt.toMutableSet(tags);
        CustomTraceSettingsDialogDelegate$showCategorySelector$1$1 customTraceSettingsDialogDelegate$showCategorySelector$1$1 = new CustomTraceSettingsDialogDelegate$showCategorySelector$1$1();
        customTraceSettingsDialogDelegate$showCategorySelector$1$1.$titles = strArr;
        customTraceSettingsDialogDelegate$showCategorySelector$1$1.$newTags = mutableSet2;
        customTraceSettingsDialogDelegate$showCategorySelector$1$1.$checkedTitleSuffixes = mutableSet;
        VarHandle.storeStoreFence();
        builder.setMultiChoiceItems(strArr, booleanArray, customTraceSettingsDialogDelegate$showCategorySelector$1$1);
        CustomTraceSettingsDialogDelegate$showCategorySelector$1$2 customTraceSettingsDialogDelegate$showCategorySelector$1$2 = new CustomTraceSettingsDialogDelegate$showCategorySelector$1$2();
        customTraceSettingsDialogDelegate$showCategorySelector$1$2.$root = textView;
        customTraceSettingsDialogDelegate$showCategorySelector$1$2.$checkedTitleSuffixes = mutableSet;
        customTraceSettingsDialogDelegate$showCategorySelector$1$2.this$0 = customTraceSettingsDialogDelegate;
        customTraceSettingsDialogDelegate$showCategorySelector$1$2.$newTags = mutableSet2;
        VarHandle.storeStoreFence();
        builder.setPositiveButton(R.string.save, customTraceSettingsDialogDelegate$showCategorySelector$1$2);
        CustomTraceSettingsDialogDelegate$showCategorySelector$1$3 customTraceSettingsDialogDelegate$showCategorySelector$1$3 = new CustomTraceSettingsDialogDelegate$showCategorySelector$1$3();
        customTraceSettingsDialogDelegate$showCategorySelector$1$3.$root = textView;
        customTraceSettingsDialogDelegate$showCategorySelector$1$3.$this_showDialog = builder;
        customTraceSettingsDialogDelegate$showCategorySelector$1$3.this$0 = customTraceSettingsDialogDelegate;
        VarHandle.storeStoreFence();
        builder.setNeutralButton(R.string.restore_default, customTraceSettingsDialogDelegate$showCategorySelector$1$3);
        builder.setNegativeButton(R.string.cancel, CustomTraceSettingsDialogDelegate$showCategorySelector$1$4.INSTANCE);
        return Unit.INSTANCE;
    }

    public CustomTraceSettingsDialogDelegate(SystemUIDialog.Factory factory, CustomTraceState customTraceState, Set<String> set, Runnable runnable) {
        this.factory = factory;
        this.customTraceState = customTraceState;
        this.tagTitles = set;
        this.onSave = runnable;
        TraceConfig traceConfig = customTraceState.getTraceConfig();
        int bufferSizeKb = traceConfig.getBufferSizeKb();
        boolean winscope = traceConfig.getWinscope();
        boolean apps = traceConfig.getApps();
        boolean longTrace = traceConfig.getLongTrace();
        boolean attachToBugreport = traceConfig.getAttachToBugreport();
        int maxLongTraceSizeMb = traceConfig.getMaxLongTraceSizeMb();
        int maxLongTraceDurationMinutes = traceConfig.getMaxLongTraceDurationMinutes();
        Set<String> tags = traceConfig.getTags();
        TraceConfig.Builder builder = new TraceConfig.Builder();
        builder.bufferSizeKb = bufferSizeKb;
        builder.winscope = winscope;
        builder.apps = apps;
        builder.longTrace = longTrace;
        builder.attachToBugreport = attachToBugreport;
        builder.maxLongTraceSizeMb = maxLongTraceSizeMb;
        builder.maxLongTraceDurationMinutes = maxLongTraceDurationMinutes;
        builder.tags = tags;
        this.builder = builder;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void beforeCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        super.beforeCreate((Dialog) systemUIDialog, bundle);
        if (systemUIDialog != null) {
            systemUIDialog.setTitle(R.string.custom_trace_settings_dialog_title);
            systemUIDialog.setView(LayoutInflater.from(systemUIDialog.getContext()).inflate(R.layout.custom_trace_settings_dialog, (ViewGroup) null));
            CustomTraceSettingsDialogDelegate$beforeCreate$1$1 customTraceSettingsDialogDelegate$beforeCreate$1$1 = new CustomTraceSettingsDialogDelegate$beforeCreate$1$1();
            customTraceSettingsDialogDelegate$beforeCreate$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            systemUIDialog.setPositiveButton(R.string.save, customTraceSettingsDialogDelegate$beforeCreate$1$1);
            systemUIDialog.setNegativeButton(R.string.cancel, CustomTraceSettingsDialogDelegate$beforeCreate$1$2.INSTANCE, true);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.factory;
        return factory.create(factory.mContext, this);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    @SuppressLint({"SetTextI18n"})
    public void onCreate(SystemUIDialog systemUIDialog, Bundle bundle) throws Resources.NotFoundException {
        String string;
        super.onCreate((Dialog) systemUIDialog, bundle);
        if (systemUIDialog != null) {
            TextView textView = (TextView) systemUIDialog.requireViewById(R.id.categories);
            String string2 = textView.getContext().getString(R.string.categories);
            Set set = this.builder.tags;
            if (set == null || set.equals(PresetTraceConfigs.getDefaultConfig().getTags())) {
                string = textView.getContext().getString(R.string.notification_alert_title);
            } else {
                Set<String> set2 = this.tagTitles;
                ArrayList arrayList = new ArrayList();
                for (Object obj : set2) {
                    String str = (String) obj;
                    Set set3 = this.builder.tags;
                    set3.getClass();
                    if (set3.contains(StringsKt__StringsKt.substringBefore(str, IssueRecordingState.TAG_TITLE_DELIMITER, str))) {
                        arrayList.add(obj);
                    }
                }
                string = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, null, 63);
            }
            textView.setText(string2 + OplusKeyguardSimInputViewController.LINE_BREAKS + string);
            CustomTraceSettingsDialogDelegate$onCreate$1$1$2 customTraceSettingsDialogDelegate$onCreate$1$1$2 = new CustomTraceSettingsDialogDelegate$onCreate$1$1$2();
            customTraceSettingsDialogDelegate$onCreate$1$1$2.this$0 = this;
            customTraceSettingsDialogDelegate$onCreate$1$1$2.$this_apply = textView;
            VarHandle.storeStoreFence();
            textView.setOnClickListener(customTraceSettingsDialogDelegate$onCreate$1$1$2);
            String string3 = systemUIDialog.getContext().getString(R.string.attach_to_bug_report);
            Switch r1 = (Switch) systemUIDialog.requireViewById(R.id.attach_to_bugreport_switch);
            r1.setChecked(this.builder.attachToBugreport);
            int i = 0;
            CustomTraceSettingsDialogDelegate$onCreate$1$2$1 customTraceSettingsDialogDelegate$onCreate$1$2$1 = new CustomTraceSettingsDialogDelegate$onCreate$1$2$1(i);
            customTraceSettingsDialogDelegate$onCreate$1$2$1.this$0 = this;
            VarHandle.storeStoreFence();
            r1.setOnCheckedChangeListener(customTraceSettingsDialogDelegate$onCreate$1$2$1);
            r1.setContentDescription(string3);
            TextView textView2 = (TextView) systemUIDialog.requireViewById(R.id.cpu_buffer_size);
            int i2 = this.builder.bufferSizeKb;
            CustomTraceSettingsDialogDelegate$onCreate$1$3 customTraceSettingsDialogDelegate$onCreate$1$3 = new CustomTraceSettingsDialogDelegate$onCreate$1$3(i);
            customTraceSettingsDialogDelegate$onCreate$1$3.this$0 = this;
            VarHandle.storeStoreFence();
            setupSingleChoiceText(textView2, R.array.buffer_size_values, R.array.buffer_size_names, i2, R.string.buffer_size, customTraceSettingsDialogDelegate$onCreate$1$3);
            TextView textView3 = (TextView) systemUIDialog.requireViewById(R.id.long_trace_size);
            int i3 = this.builder.maxLongTraceSizeMb;
            int i4 = 2;
            CustomTraceSettingsDialogDelegate$onCreate$1$3 customTraceSettingsDialogDelegate$onCreate$1$32 = new CustomTraceSettingsDialogDelegate$onCreate$1$3(i4);
            customTraceSettingsDialogDelegate$onCreate$1$32.this$0 = this;
            VarHandle.storeStoreFence();
            setupSingleChoiceText(textView3, R.array.long_trace_size_values, R.array.long_trace_size_names, i3, R.string.max_long_trace_size, customTraceSettingsDialogDelegate$onCreate$1$32);
            TextView textView4 = (TextView) systemUIDialog.requireViewById(R.id.long_trace_duration);
            int i5 = this.builder.maxLongTraceDurationMinutes;
            int i6 = 1;
            CustomTraceSettingsDialogDelegate$onCreate$1$3 customTraceSettingsDialogDelegate$onCreate$1$33 = new CustomTraceSettingsDialogDelegate$onCreate$1$3(i6);
            customTraceSettingsDialogDelegate$onCreate$1$33.this$0 = this;
            VarHandle.storeStoreFence();
            setupSingleChoiceText(textView4, R.array.long_trace_duration_values, R.array.long_trace_duration_names, i5, R.string.max_long_trace_duration, customTraceSettingsDialogDelegate$onCreate$1$33);
            String string4 = systemUIDialog.getContext().getString(R.string.long_traces);
            Switch r3 = (Switch) systemUIDialog.requireViewById(R.id.long_traces_switch);
            r3.setChecked(this.builder.longTrace);
            CustomTraceSettingsDialogDelegate$$ExternalSyntheticLambda0 customTraceSettingsDialogDelegate$$ExternalSyntheticLambda0 = new CustomTraceSettingsDialogDelegate$$ExternalSyntheticLambda0();
            customTraceSettingsDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
            customTraceSettingsDialogDelegate$$ExternalSyntheticLambda0.f$1 = r3;
            VarHandle.storeStoreFence();
            Lazy lazy = LazyKt__LazyJVMKt.lazy(customTraceSettingsDialogDelegate$$ExternalSyntheticLambda0);
            float fFloatValue = r3.isChecked() ? 1.0f : ((Number) lazy.getValue()).floatValue();
            textView4.setAlpha(fFloatValue);
            textView3.setAlpha(fFloatValue);
            CustomTraceSettingsDialogDelegate$onCreate$1$4$1 customTraceSettingsDialogDelegate$onCreate$1$4$1 = new CustomTraceSettingsDialogDelegate$onCreate$1$4$1();
            customTraceSettingsDialogDelegate$onCreate$1$4$1.this$0 = this;
            customTraceSettingsDialogDelegate$onCreate$1$4$1.$longTraceDurationText = textView4;
            customTraceSettingsDialogDelegate$onCreate$1$4$1.$longTraceSizeText = textView3;
            customTraceSettingsDialogDelegate$onCreate$1$4$1.$disabledAlpha$delegate = lazy;
            VarHandle.storeStoreFence();
            r3.setOnCheckedChangeListener(customTraceSettingsDialogDelegate$onCreate$1$4$1);
            r3.setContentDescription(string4);
            String string5 = systemUIDialog.getContext().getString(R.string.winscope_tracing);
            Switch r32 = (Switch) systemUIDialog.requireViewById(R.id.winscope_switch);
            r32.setChecked(this.builder.winscope);
            CustomTraceSettingsDialogDelegate$onCreate$1$2$1 customTraceSettingsDialogDelegate$onCreate$1$2$12 = new CustomTraceSettingsDialogDelegate$onCreate$1$2$1(i6);
            customTraceSettingsDialogDelegate$onCreate$1$2$12.this$0 = this;
            VarHandle.storeStoreFence();
            r32.setOnCheckedChangeListener(customTraceSettingsDialogDelegate$onCreate$1$2$12);
            r32.setContentDescription(string5);
            String string6 = systemUIDialog.getContext().getString(R.string.trace_debuggable_applications);
            Switch r4 = (Switch) systemUIDialog.requireViewById(R.id.trace_debuggable_apps_switch);
            r4.setChecked(this.builder.apps);
            CustomTraceSettingsDialogDelegate$onCreate$1$2$1 customTraceSettingsDialogDelegate$onCreate$1$2$13 = new CustomTraceSettingsDialogDelegate$onCreate$1$2$1(i4);
            customTraceSettingsDialogDelegate$onCreate$1$2$13.this$0 = this;
            VarHandle.storeStoreFence();
            r4.setOnCheckedChangeListener(customTraceSettingsDialogDelegate$onCreate$1$2$13);
            r4.setContentDescription(string6);
            ((TextView) systemUIDialog.requireViewById(R.id.long_traces_switch_label)).setText(string4);
            ((TextView) systemUIDialog.requireViewById(R.id.debuggable_apps_switch_label)).setText(string6);
            ((TextView) systemUIDialog.requireViewById(R.id.winscope_switch_label)).setText(string5);
            ((TextView) systemUIDialog.requireViewById(R.id.attach_to_bugreport_switch_label)).setText(string3);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
        super.onStop(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }

    public final void setupSingleChoiceText(TextView textView, int i, int i2, int i3, int i4, Consumer consumer) throws Resources.NotFoundException {
        String[] stringArray = textView.getResources().getStringArray(i);
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            arrayList.add(Integer.valueOf(Integer.parseInt(str)));
        }
        String[] stringArray2 = textView.getResources().getStringArray(i2);
        int iIndexOf = arrayList.indexOf(Integer.valueOf(i3));
        textView.setText(textView.getResources().getString(i4) + OplusKeyguardSimInputViewController.LINE_BREAKS + stringArray2[iIndexOf]);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$this_setupSingleChoiceText = textView;
        anonymousClass1.$alertTitleRes = i4;
        anonymousClass1.$names = stringArray2;
        anonymousClass1.$startingIndex = iIndexOf;
        anonymousClass1.$onChosen = consumer;
        anonymousClass1.$values = arrayList;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(anonymousClass1);
    }
}

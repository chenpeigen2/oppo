package com.android.systemui.clock.ui.viewmodel;

import android.icu.text.DateTimePatternGenerator;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.clock.domain.interactor.ClockInteractor;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.util.time.DateFormatUtil;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClockViewModel extends HydratedActivatable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(ClockViewModel.class, "contentDescriptionText", "getContentDescriptionText()Ljava/lang/String;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, ClockViewModel.class, "clockText", "getClockText()Ljava/lang/String;", 0), new PropertyReference1Impl(ClockViewModel.class, "longerDateText", "getLongerDateText()Ljava/lang/String;", 0), new PropertyReference1Impl(ClockViewModel.class, "shorterDateText", "getShorterDateText()Ljava/lang/String;", 0)};
    private final Flow _clockText;
    private final Flow _contentDescriptionText;
    private final AmPmStyle amPmStyle;
    private final ReadOnlyProperty clockText$delegate;
    private final Flow clockTextFormat;
    private final Flow contentDescriptionFormat;
    private final ReadOnlyProperty contentDescriptionText$delegate;
    private final DateFormatUtil dateFormatUtil;
    public DateTimePatternGenerator dateTimePatternGenerator;
    private final ReadOnlyProperty longerDateText$delegate;
    private final ReadOnlyProperty shorterDateText$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ClockViewModel create(AmPmStyle amPmStyle);
    }

    public ClockViewModel(ClockInteractor clockInteractor, DateFormatUtil dateFormatUtil, AmPmStyle amPmStyle) {
        super(3, null, false);
        this.dateFormatUtil = dateFormatUtil;
        this.amPmStyle = amPmStyle;
        Flow flowCombine = FlowKt.combine(clockInteractor.getOnTimeFormatChange(), clockInteractor.getShowSeconds(), new ClockViewModel$contentDescriptionFormat$1(this, null));
        this.contentDescriptionFormat = flowCombine;
        Flow flowCombine2 = FlowKt.combine(flowCombine, clockInteractor.getCurrentTime(), new ClockViewModel$_contentDescriptionText$1(3, null));
        this._contentDescriptionText = flowCombine2;
        Hydrator.StateDelegateProvider stateDelegateProviderHydratedStateOf = hydratedStateOf(flowCombine2, (Flow) ((Date) clockInteractor.getCurrentTime().getValue()).toString());
        KProperty[] kPropertyArr = $$delegatedProperties;
        this.contentDescriptionText$delegate = stateDelegateProviderHydratedStateOf.provideDelegate(this, kPropertyArr[0]);
        Flow flowCombine3 = FlowKt.combine(clockInteractor.getOnTimeFormatChange(), clockInteractor.getShowSeconds(), new ClockViewModel$clockTextFormat$1(this, null));
        this.clockTextFormat = flowCombine3;
        Flow flowCombine4 = FlowKt.combine(flowCombine3, clockInteractor.getCurrentTime(), new ClockViewModel$_clockText$1(3, null));
        this._clockText = flowCombine4;
        this.clockText$delegate = hydratedStateOf(flowCombine4, (Flow) ((Date) clockInteractor.getCurrentTime().getValue()).toString()).provideDelegate(this, kPropertyArr[1]);
        this.longerDateText$delegate = hydratedStateOf(FlowKt.combine(clockInteractor.getLongerDateFormat(), clockInteractor.getCurrentTime(), new ClockViewModel$longerDateText$2(3, null)), (Flow) "").provideDelegate(this, kPropertyArr[2]);
        this.shorterDateText$delegate = hydratedStateOf(FlowKt.combine(clockInteractor.getShorterDateFormat(), clockInteractor.getCurrentTime(), new ClockViewModel$shorterDateText$2(3, null)), (Flow) "").provideDelegate(this, kPropertyArr[3]);
    }

    public static final String access$getClockTextFormatString(ClockViewModel clockViewModel, boolean z) {
        String strConcat = clockViewModel.dateFormatUtil.is24HourFormat() ? "H:mm" : "h:mm";
        if (z) {
            strConcat = strConcat.concat(":ss");
        }
        return (clockViewModel.amPmStyle != AmPmStyle.Shown || clockViewModel.dateFormatUtil.is24HourFormat()) ? strConcat : strConcat.concat(" a");
    }

    public static final String access$getContentDescriptionFormatString(ClockViewModel clockViewModel, boolean z) {
        clockViewModel.getClass();
        clockViewModel.dateTimePatternGenerator = DateTimePatternGenerator.getInstance(Locale.getDefault());
        String strConcat = clockViewModel.dateFormatUtil.is24HourFormat() ? "Hm" : "hm";
        if (z) {
            strConcat = strConcat.concat("s");
        }
        DateTimePatternGenerator dateTimePatternGenerator = clockViewModel.dateTimePatternGenerator;
        if (dateTimePatternGenerator == null) {
            dateTimePatternGenerator = null;
        }
        return dateTimePatternGenerator.getBestPattern(strConcat);
    }

    public final String getClockText() {
        return (String) this.clockText$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final String getContentDescriptionText() {
        return (String) this.contentDescriptionText$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final String getLongerDateText() {
        return (String) this.longerDateText$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final String getShorterDateText() {
        return (String) this.shorterDateText$delegate.getValue(this, $$delegatedProperties[3]);
    }
}

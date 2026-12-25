package com.android.systemui.qs.tiles.impl.alarm.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.alarm.domain.model.AlarmTileModel;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.TimeZone;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AlarmTileMapper implements QSTileDataToStateMapper {
    public static final Companion Companion = new Companion();
    private static final DateTimeFormatter formatter12Hour = DateTimeFormatter.ofPattern("E hh:mm a");
    private static final DateTimeFormatter formatter24Hour = DateTimeFormatter.ofPattern("E HH:mm");
    private static final DateTimeFormatter formatterDateOnly = DateTimeFormatter.ofPattern("E MMM d");
    private final SystemClock clock;
    private final Resources resources;
    private final Resources.Theme theme;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DateTimeFormatter getFormatter12Hour() {
            return AlarmTileMapper.formatter12Hour;
        }

        public final DateTimeFormatter getFormatter24Hour() {
            return AlarmTileMapper.formatter24Hour;
        }

        public final DateTimeFormatter getFormatterDateOnly() {
            return AlarmTileMapper.formatterDateOnly;
        }
    }

    public static Unit $r8$lambda$NQpQGNF6zMFT7i6zZteGAqG_elA(AlarmTileModel alarmTileModel, AlarmTileMapper alarmTileMapper, QSTileState.Builder builder) {
        if (alarmTileModel instanceof AlarmTileModel.NextAlarmSet) {
            builder.setActivationState(QSTileState.ActivationState.ACTIVE);
            AlarmTileModel.NextAlarmSet nextAlarmSet = (AlarmTileModel.NextAlarmSet) alarmTileModel;
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(nextAlarmSet.getAlarmClockInfo().getTriggerTime()), TimeZone.getDefault().toZoneId());
            ((SystemClockImpl) alarmTileMapper.clock).getClass();
            if (localDateTimeOfInstant.compareTo((ChronoLocalDateTime<?>) LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), TimeZone.getDefault().toZoneId()).plusWeeks(1L).withSecond(0).withNano(0)) >= 0) {
                builder.setSecondaryLabel(formatterDateOnly.format(localDateTimeOfInstant));
            } else {
                builder.setSecondaryLabel(nextAlarmSet.is24HourFormat ? formatter24Hour.format(localDateTimeOfInstant) : formatter12Hour.format(localDateTimeOfInstant));
            }
        } else {
            if (!(alarmTileModel instanceof AlarmTileModel.NoAlarmSet)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            builder.setActivationState(QSTileState.ActivationState.INACTIVE);
            builder.setSecondaryLabel(alarmTileMapper.resources.getString(R.string.qs_alarm_tile_no_alarm));
        }
        builder.setIcon(new Icon.Loaded(alarmTileMapper.resources.getDrawable(R.drawable.ic_alarm, alarmTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.ic_alarm), 8));
        builder.setSideViewIcon(QSTileState.SideViewIcon.Chevron.INSTANCE);
        builder.setContentDescription(builder.getLabel());
        builder.setSupportedActions(SetsKt__SetsJVMKt.setOf(QSTileState.UserAction.CLICK));
        return Unit.INSTANCE;
    }

    public AlarmTileMapper(Resources resources, Resources.Theme theme, SystemClock systemClock) {
        this.resources = resources;
        this.theme = theme;
        this.clock = systemClock;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public QSTileState map(QSTileConfig qSTileConfig, AlarmTileModel alarmTileModel) {
        QSTileState.Companion companion = QSTileState.Companion;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig uiConfig = qSTileConfig.getUiConfig();
        AlarmTileMapper$$ExternalSyntheticLambda0 alarmTileMapper$$ExternalSyntheticLambda0 = new AlarmTileMapper$$ExternalSyntheticLambda0();
        alarmTileMapper$$ExternalSyntheticLambda0.f$0 = alarmTileModel;
        alarmTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return companion.build(resources, theme, uiConfig, alarmTileMapper$$ExternalSyntheticLambda0);
    }
}

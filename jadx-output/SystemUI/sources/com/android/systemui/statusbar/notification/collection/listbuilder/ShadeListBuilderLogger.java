package com.android.systemui.statusbar.notification.collection.listbuilder;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Invalidator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifStabilityManager;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.Pluggable;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeListBuilderLogger {
    private final LogBuffer buffer;

    public ShadeListBuilderLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final boolean getLogRankInFinalList() {
        return false;
    }

    public final void logDuplicateSummary(int i, GroupEntry groupEntry, NotificationEntry notificationEntry, NotificationEntry notificationEntry2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.WARNING;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(groupEntry));
        logMessageObtain.setStr2(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setStr3(NotificationUtilsKt.getLogKeyNonNull(notificationEntry2));
        logBuffer.commit(logMessageObtain);
    }

    public final void logDuplicateTopLevelKey(int i, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.WARNING;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(NotificationUtilsKt.logKey(str));
        logBuffer.commit(logMessageObtain);
    }

    public final void logEndBuildList(int i, int i2, int i3, int i4, int i5, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setInt1(i2);
        logMessageObtain.setInt2(i3);
        logMessageObtain.setLong2(i4);
        logMessageObtain.setDouble1(i5);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logEntryAttachStateChanged(int i, PipelineEntry pipelineEntry, PipelineEntry pipelineEntry2, PipelineEntry pipelineEntry3) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(pipelineEntry));
        logMessageObtain.setStr2(pipelineEntry2 != null ? NotificationUtilsKt.getLogKeyNonNull(pipelineEntry2) : null);
        logMessageObtain.setStr3(pipelineEntry3 != null ? NotificationUtilsKt.getLogKeyNonNull(pipelineEntry3) : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logFilterChanged(int i, NotifFilter notifFilter, NotifFilter notifFilter2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(notifFilter != null ? notifFilter.getName() : null);
        logMessageObtain.setStr2(notifFilter2 != null ? notifFilter2.getName() : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logFinalList(List<? extends PipelineEntry> list) {
        if (list.isEmpty()) {
            LogBuffer logBuffer = this.buffer;
            LogLevel logLevel = LogLevel.DEBUG;
            ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(11);
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                logBuffer.commit(logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null));
            }
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            PipelineEntry pipelineEntry = list.get(i);
            logPipelineEntry(pipelineEntry, i, "");
            if (pipelineEntry instanceof BundleEntry) {
                int i2 = 0;
                for (ListEntry listEntry : ((BundleEntry) pipelineEntry).getChildren()) {
                    int i3 = i2 + 1;
                    logPipelineEntry(listEntry, i2, "  ");
                    if (listEntry instanceof GroupEntry) {
                        logGroupEntry((GroupEntry) listEntry, "  ");
                    }
                    i2 = i3;
                }
            }
            if (pipelineEntry instanceof GroupEntry) {
                logGroupEntry((GroupEntry) pipelineEntry, "");
            }
        }
    }

    public final void logFinalizeFilterInvalidated(NotifFilter notifFilter, int i, String str) {
        logPluggableInvalidated("Finalize NotifFilter", notifFilter, i, str);
    }

    public final void logGroupEntry(GroupEntry groupEntry, String str) {
        NotificationEntry summary = groupEntry.getSummary();
        if (summary != null) {
            LogBuffer logBuffer = this.buffer;
            LogLevel logLevel = LogLevel.DEBUG;
            ShadeListBuilderLogger$$ExternalSyntheticLambda15 shadeListBuilderLogger$$ExternalSyntheticLambda15 = new ShadeListBuilderLogger$$ExternalSyntheticLambda15(1);
            shadeListBuilderLogger$$ExternalSyntheticLambda15.f$0 = str;
            VarHandle.storeStoreFence();
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda15, null);
                logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(summary));
                logMessageObtain.setBool1(false);
                logMessageObtain.setInt2(summary.getRanking().getRank());
                logBuffer.commit(logMessageObtain);
            }
        }
        int size = groupEntry.getChildren().size();
        for (int i = 0; i < size; i++) {
            NotificationEntry notificationEntry = groupEntry.getChildren().get(i);
            LogBuffer logBuffer2 = this.buffer;
            LogLevel logLevel2 = LogLevel.DEBUG;
            ShadeListBuilderLogger$$ExternalSyntheticLambda15 shadeListBuilderLogger$$ExternalSyntheticLambda152 = new ShadeListBuilderLogger$$ExternalSyntheticLambda15(2);
            shadeListBuilderLogger$$ExternalSyntheticLambda152.f$0 = str;
            VarHandle.storeStoreFence();
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                LogMessage logMessageObtain2 = logBuffer2.obtain("ShadeListBuilder", logLevel2, shadeListBuilderLogger$$ExternalSyntheticLambda152, null);
                logMessageObtain2.setInt1(i);
                notificationEntry.getClass();
                logMessageObtain2.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
                logMessageObtain2.setBool1(false);
                logMessageObtain2.setInt2(notificationEntry.getRanking().getRank());
                logBuffer2.commit(logMessageObtain2);
            }
        }
    }

    public final void logGroupPruningSuppressed(int i, PipelineEntry pipelineEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(16);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(pipelineEntry != null ? NotificationUtilsKt.getLogKeyNonNull(pipelineEntry) : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logNotifComparatorInvalidated(NotifComparator notifComparator, int i, String str) {
        logPluggableInvalidated("NotifComparator", notifComparator, i, str);
    }

    public final void logNotifSectionInvalidated(NotifSectioner notifSectioner, int i, String str) {
        logPluggableInvalidated("NotifSection", notifSectioner, i, str);
    }

    public final void logOnBuildList(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logParentChangeSuppressedStarted(int i, PipelineEntry pipelineEntry, PipelineEntry pipelineEntry2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(12);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(pipelineEntry != null ? NotificationUtilsKt.getLogKeyNonNull(pipelineEntry) : null);
        logMessageObtain.setStr2(pipelineEntry2 != null ? NotificationUtilsKt.getLogKeyNonNull(pipelineEntry2) : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logParentChangeSuppressedStopped(int i, PipelineEntry pipelineEntry, PipelineEntry pipelineEntry2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(pipelineEntry != null ? NotificationUtilsKt.getLogKeyNonNull(pipelineEntry) : null);
        logMessageObtain.setStr2(pipelineEntry2 != null ? NotificationUtilsKt.getLogKeyNonNull(pipelineEntry2) : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logParentChanged(int i, PipelineEntry pipelineEntry, PipelineEntry pipelineEntry2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(14);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(pipelineEntry != null ? NotificationUtilsKt.getLogKeyNonNull(pipelineEntry) : null);
        logMessageObtain.setStr2(pipelineEntry2 != null ? NotificationUtilsKt.getLogKeyNonNull(pipelineEntry2) : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPipelineEntry(PipelineEntry pipelineEntry, int i, String str) {
        String strValueOf;
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeListBuilderLogger$$ExternalSyntheticLambda15 shadeListBuilderLogger$$ExternalSyntheticLambda15 = new ShadeListBuilderLogger$$ExternalSyntheticLambda15(0);
        shadeListBuilderLogger$$ExternalSyntheticLambda15.f$0 = str;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda15, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(pipelineEntry));
        logMessageObtain.setBool1(false);
        if (pipelineEntry instanceof BundleEntry) {
            String key = pipelineEntry.getKey();
            ListEntry listEntry = (ListEntry) CollectionsKt___CollectionsKt.getOrNull(((BundleEntry) pipelineEntry).getChildren(), 0);
            NotificationEntry representativeEntry = listEntry != null ? listEntry.getRepresentativeEntry() : null;
            representativeEntry.getClass();
            strValueOf = PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(representativeEntry.getRanking().getRank(), key, UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        } else {
            ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
            listEntryAsListEntry.getClass();
            NotificationEntry representativeEntry2 = listEntryAsListEntry.getRepresentativeEntry();
            representativeEntry2.getClass();
            strValueOf = String.valueOf(representativeEntry2.getRanking().getRank());
        }
        logMessageObtain.setStr2(strValueOf);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPipelineRunSuppressed() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logPluggableInvalidated(String str, Pluggable pluggable, int i, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(13);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(pluggable.getName());
        logMessageObtain.setInt1(i);
        logMessageObtain.setStr3(str2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPreGroupFilterInvalidated(NotifFilter notifFilter, int i, String str) {
        logPluggableInvalidated("Pre-group NotifFilter", notifFilter, i, str);
    }

    public final void logPreRenderInvalidated(Invalidator invalidator, int i, String str) {
        logPluggableInvalidated("Pre-render Invalidator", invalidator, i, str);
    }

    public final void logPromoterChanged(int i, NotifPromoter notifPromoter, NotifPromoter notifPromoter2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(notifPromoter != null ? notifPromoter.getName() : null);
        logMessageObtain.setStr2(notifPromoter2 != null ? notifPromoter2.getName() : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logPromoterInvalidated(NotifPromoter notifPromoter, int i, String str) {
        logPluggableInvalidated("NotifPromoter", notifPromoter, i, str);
    }

    public final void logPrunedReasonChanged(int i, String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(15);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logReorderingAllowedInvalidated(NotifStabilityManager notifStabilityManager, int i, String str) {
        logPluggableInvalidated("ReorderingNowAllowed", notifStabilityManager, i, str);
    }

    public final void logSectionChangeSuppressed(int i, NotifSection notifSection, NotifSection notifSection2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(notifSection != null ? notifSection.getLabel() : null);
        logMessageObtain.setStr2(notifSection2 != null ? notifSection2.getLabel() : null);
        logBuffer.commit(logMessageObtain);
    }

    public final void logSectionChanged(int i, NotifSection notifSection, NotifSection notifSection2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        ShadeListBuilderLogger$$ExternalSyntheticLambda0 shadeListBuilderLogger$$ExternalSyntheticLambda0 = new ShadeListBuilderLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("ShadeListBuilder", logLevel, shadeListBuilderLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(i);
        logMessageObtain.setStr1(notifSection != null ? notifSection.getLabel() : null);
        logMessageObtain.setStr2(notifSection2 != null ? notifSection2.getLabel() : null);
        logBuffer.commit(logMessageObtain);
    }
}

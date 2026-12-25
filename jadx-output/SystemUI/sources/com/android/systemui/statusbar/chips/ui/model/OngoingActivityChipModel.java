package com.android.systemui.statusbar.chips.ui.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.ComposableControllerFactory;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.statusbar.chips.ui.model.Chronometer;
import com.android.systemui.util.time.SystemClock;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OngoingActivityChipModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ChipIcon {
        public final boolean hasEmbeddedPadding;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class SingleColorIcon extends ChipIcon {
            private final Icon impl;

            public SingleColorIcon(Icon icon) {
                super(false);
                this.impl = icon;
            }

            public final Icon component1() {
                return this.impl;
            }

            public final SingleColorIcon copy(Icon icon) {
                return new SingleColorIcon(icon);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SingleColorIcon) && Intrinsics.areEqual(this.impl, ((SingleColorIcon) obj).impl);
            }

            public final Icon getImpl() {
                return this.impl;
            }

            public final int hashCode() {
                return this.impl.hashCode();
            }

            public String toString() {
                return "SingleColorIcon(impl=" + this.impl + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class StatusBarNotificationIcon extends ChipIcon {
            private final ContentDescription contentDescription;
            private final String notificationKey;

            public StatusBarNotificationIcon(String str, ContentDescription contentDescription) {
                super(true);
                this.notificationKey = str;
                this.contentDescription = contentDescription;
            }

            public final String component1() {
                return this.notificationKey;
            }

            public final ContentDescription component2() {
                return this.contentDescription;
            }

            public final StatusBarNotificationIcon copy(String str, ContentDescription contentDescription) {
                return new StatusBarNotificationIcon(str, contentDescription);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StatusBarNotificationIcon)) {
                    return false;
                }
                StatusBarNotificationIcon statusBarNotificationIcon = (StatusBarNotificationIcon) obj;
                return Intrinsics.areEqual(this.notificationKey, statusBarNotificationIcon.notificationKey) && Intrinsics.areEqual(this.contentDescription, statusBarNotificationIcon.contentDescription);
            }

            public final ContentDescription getContentDescription() {
                return this.contentDescription;
            }

            public final String getNotificationKey() {
                return this.notificationKey;
            }

            public final int hashCode() {
                return this.contentDescription.hashCode() + (this.notificationKey.hashCode() * 31);
            }

            public String toString() {
                return "StatusBarNotificationIcon(notificationKey=" + this.notificationKey + ", contentDescription=" + this.contentDescription + ")";
            }
        }

        public ChipIcon(boolean z) {
            this.hasEmbeddedPadding = z;
        }

        public boolean getHasEmbeddedPadding() {
            return this.hasEmbeddedPadding;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class DecorativeIcon {
        private final Shape backgroundShape;
        private final ColorsModel colors;
        private final Icon icon;

        public DecorativeIcon(Icon icon, Shape shape, ColorsModel colorsModel) {
            this.icon = icon;
            this.backgroundShape = shape;
            this.colors = colorsModel;
        }

        public final Icon component1() {
            return this.icon;
        }

        public final Shape component2() {
            return this.backgroundShape;
        }

        public final ColorsModel component3() {
            return this.colors;
        }

        public final DecorativeIcon copy(Icon icon, Shape shape, ColorsModel colorsModel) {
            return new DecorativeIcon(icon, shape, colorsModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DecorativeIcon)) {
                return false;
            }
            DecorativeIcon decorativeIcon = (DecorativeIcon) obj;
            return Intrinsics.areEqual(this.icon, decorativeIcon.icon) && Intrinsics.areEqual(this.backgroundShape, decorativeIcon.backgroundShape) && Intrinsics.areEqual(this.colors, decorativeIcon.colors);
        }

        public final Shape getBackgroundShape() {
            return this.backgroundShape;
        }

        public final ColorsModel getColors() {
            return this.colors;
        }

        public final Icon getIcon() {
            return this.icon;
        }

        public final int hashCode() {
            return this.colors.hashCode() + ((this.backgroundShape.hashCode() + (this.icon.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "DecorativeIcon(icon=" + this.icon + ", backgroundShape=" + this.backgroundShape + ", colors=" + this.colors + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class TransitionManager {
        private final ComposableControllerFactory controllerFactory;
        public final boolean hideChipForTransition;
        private final Function0 registerTransition;
        private final Function0 unregisterTransition;

        public TransitionManager(ComposableControllerFactory composableControllerFactory, Function0 function0, Function0 function02, boolean z) {
            this.controllerFactory = composableControllerFactory;
            this.registerTransition = function0;
            this.unregisterTransition = function02;
            this.hideChipForTransition = z;
        }

        public final ComposableControllerFactory component1() {
            return this.controllerFactory;
        }

        public final Function0 component2() {
            return this.registerTransition;
        }

        public final Function0 component3() {
            return this.unregisterTransition;
        }

        public final TransitionManager copy(ComposableControllerFactory composableControllerFactory, Function0 function0, Function0 function02, boolean z) {
            return new TransitionManager(composableControllerFactory, function0, function02, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TransitionManager)) {
                return false;
            }
            TransitionManager transitionManager = (TransitionManager) obj;
            return Intrinsics.areEqual(this.controllerFactory, transitionManager.controllerFactory) && Intrinsics.areEqual(this.registerTransition, transitionManager.registerTransition) && Intrinsics.areEqual(this.unregisterTransition, transitionManager.unregisterTransition) && this.hideChipForTransition == transitionManager.hideChipForTransition;
        }

        public final ComposableControllerFactory getControllerFactory() {
            return this.controllerFactory;
        }

        public final boolean getHideChipForTransition() {
            return this.hideChipForTransition;
        }

        public final Function0 getRegisterTransition() {
            return this.registerTransition;
        }

        public final Function0 getUnregisterTransition() {
            return this.unregisterTransition;
        }

        public final int hashCode() {
            ComposableControllerFactory composableControllerFactory = this.controllerFactory;
            return Boolean.hashCode(this.hideChipForTransition) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((composableControllerFactory == null ? 0 : composableControllerFactory.hashCode()) * 31, 31, this.registerTransition), 31, this.unregisterTransition);
        }

        public String toString() {
            return "TransitionManager(controllerFactory=" + this.controllerFactory + ", registerTransition=" + this.registerTransition + ", unregisterTransition=" + this.unregisterTransition + ", hideChipForTransition=" + this.hideChipForTransition + ")";
        }
    }

    public abstract String getLogName();

    public abstract TransitionManager getTransitionManager();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface ClickBehavior {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class HideHeadsUpNotification implements ClickBehavior {
            private final Function0 onClick;

            public HideHeadsUpNotification(Function0 function0) {
                this.onClick = function0;
            }

            public final Function0 component1() {
                return this.onClick;
            }

            public final HideHeadsUpNotification copy(Function0 function0) {
                return new HideHeadsUpNotification(function0);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof HideHeadsUpNotification) && Intrinsics.areEqual(this.onClick, ((HideHeadsUpNotification) obj).onClick);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.ClickBehavior
            public Integer getCustomOnClickLabel() {
                return Integer.valueOf(R.string.status_bar_chip_custom_a11y_action_collapse_notification);
            }

            public final Function0 getOnClick() {
                return this.onClick;
            }

            public final int hashCode() {
                return this.onClick.hashCode();
            }

            public String toString() {
                return "HideHeadsUpNotification(onClick=" + this.onClick + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ShowHeadsUpNotification implements ClickBehavior {
            private final Function0 onClick;

            public ShowHeadsUpNotification(Function0 function0) {
                this.onClick = function0;
            }

            public final Function0 component1() {
                return this.onClick;
            }

            public final ShowHeadsUpNotification copy(Function0 function0) {
                return new ShowHeadsUpNotification(function0);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ShowHeadsUpNotification) && Intrinsics.areEqual(this.onClick, ((ShowHeadsUpNotification) obj).onClick);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.ClickBehavior
            public Integer getCustomOnClickLabel() {
                return Integer.valueOf(R.string.status_bar_chip_custom_a11y_action_expand_notification);
            }

            public final Function0 getOnClick() {
                return this.onClick;
            }

            public final int hashCode() {
                return this.onClick.hashCode();
            }

            public String toString() {
                return "ShowHeadsUpNotification(onClick=" + this.onClick + ")";
            }
        }

        Integer getCustomOnClickLabel();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ExpandAction implements ClickBehavior {
            private final Void customOnClickLabel;
            private final Function1 onClick;

            public ExpandAction(Function1 function1) {
                this.onClick = function1;
            }

            public final Function1 component1() {
                return this.onClick;
            }

            public final ExpandAction copy(Function1 function1) {
                return new ExpandAction(function1);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ExpandAction) && Intrinsics.areEqual(this.onClick, ((ExpandAction) obj).onClick);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.ClickBehavior
            public /* bridge */ /* synthetic */ Integer getCustomOnClickLabel() {
                return (Integer) m6732getCustomOnClickLabel();
            }

            public final Function1 getOnClick() {
                return this.onClick;
            }

            public final int hashCode() {
                return this.onClick.hashCode();
            }

            public String toString() {
                return "ExpandAction(onClick=" + this.onClick + ")";
            }

            /* renamed from: getCustomOnClickLabel, reason: collision with other method in class */
            public Void m6732getCustomOnClickLabel() {
                return this.customOnClickLabel;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class None implements ClickBehavior {
            public static final None INSTANCE = new None();
            private static final Void customOnClickLabel = null;

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof None);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.ClickBehavior
            public /* bridge */ /* synthetic */ Integer getCustomOnClickLabel() {
                return (Integer) m6733getCustomOnClickLabel();
            }

            public final int hashCode() {
                return 441437691;
            }

            public String toString() {
                return "None";
            }

            /* renamed from: getCustomOnClickLabel, reason: collision with other method in class */
            public Void m6733getCustomOnClickLabel() {
                return customOnClickLabel;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Inactive extends OngoingActivityChipModel {
        private final String logName;
        public final boolean shouldAnimate;
        private final TransitionManager transitionManager;

        public Inactive(boolean z, TransitionManager transitionManager) {
            this.shouldAnimate = z;
            this.transitionManager = transitionManager;
            this.logName = OplusLockIconView$$ExternalSyntheticOutline0.m("Inactive(anim=", ")", z);
        }

        public final TransitionManager component2() {
            return this.transitionManager;
        }

        public final Inactive copy(boolean z, TransitionManager transitionManager) {
            return new Inactive(z, transitionManager);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Inactive)) {
                return false;
            }
            Inactive inactive = (Inactive) obj;
            return this.shouldAnimate == inactive.shouldAnimate && Intrinsics.areEqual(this.transitionManager, inactive.transitionManager);
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel
        public String getLogName() {
            return this.logName;
        }

        public final boolean getShouldAnimate() {
            return this.shouldAnimate;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel
        public TransitionManager getTransitionManager() {
            return this.transitionManager;
        }

        public final int hashCode() {
            int iHashCode = Boolean.hashCode(this.shouldAnimate) * 31;
            TransitionManager transitionManager = this.transitionManager;
            return iHashCode + (transitionManager == null ? 0 : transitionManager.hashCode());
        }

        public String toString() {
            return "Inactive(shouldAnimate=" + this.shouldAnimate + ", transitionManager=" + this.transitionManager + ")";
        }

        public /* synthetic */ Inactive(int i) {
            this((i & 1) != 0, null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Content {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Countdown extends Content {
            private final String logName;
            public final long secondsUntilStarted;

            public Countdown(long j) {
                this.secondsUntilStarted = j;
                this.logName = PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(j, "Countdown(", ")");
            }

            public final Countdown copy(long j) {
                return new Countdown(j);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Countdown) && this.secondsUntilStarted == ((Countdown) obj).secondsUntilStarted;
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content
            public String getLogName() {
                return this.logName;
            }

            public final long getSecondsUntilStarted() {
                return this.secondsUntilStarted;
            }

            public final int hashCode() {
                return Long.hashCode(this.secondsUntilStarted);
            }

            public String toString() {
                return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(this.secondsUntilStarted, "Countdown(secondsUntilStarted=", ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class IconOnly extends Content {
            public static final IconOnly INSTANCE = new IconOnly();
            private static final String logName = "IconOnly";

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof IconOnly);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content
            public String getLogName() {
                return logName;
            }

            public final int hashCode() {
                return 8674985;
            }

            public String toString() {
                return "IconOnly";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ShortTimeDelta extends Content {
            private final String logName;
            public final long time;
            private final SystemClock timeSource;

            public ShortTimeDelta(long j, SystemClock systemClock) {
                this.time = j;
                this.timeSource = systemClock;
                this.logName = PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(j, "ShortTimeDelta(time=", ")");
            }

            public final SystemClock component2() {
                return this.timeSource;
            }

            public final ShortTimeDelta copy(long j, SystemClock systemClock) {
                return new ShortTimeDelta(j, systemClock);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ShortTimeDelta)) {
                    return false;
                }
                ShortTimeDelta shortTimeDelta = (ShortTimeDelta) obj;
                return this.time == shortTimeDelta.time && Intrinsics.areEqual(this.timeSource, shortTimeDelta.timeSource);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content
            public String getLogName() {
                return this.logName;
            }

            public final long getTime() {
                return this.time;
            }

            public final SystemClock getTimeSource() {
                return this.timeSource;
            }

            public final int hashCode() {
                return this.timeSource.hashCode() + (Long.hashCode(this.time) * 31);
            }

            public String toString() {
                return "ShortTimeDelta(time=" + this.time + ", timeSource=" + this.timeSource + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class Text extends Content {
            private final String logName;
            private final String text;

            public Text(String str) {
                this.text = str;
                this.logName = Bundler$$ExternalSyntheticOutline0.m("Text(", str, ")");
            }

            public final String component1() {
                return this.text;
            }

            public final Text copy(String str) {
                return new Text(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Text) && Intrinsics.areEqual(this.text, ((Text) obj).text);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content
            public String getLogName() {
                return this.logName;
            }

            public final String getText() {
                return this.text;
            }

            public final int hashCode() {
                return this.text.hashCode();
            }

            public String toString() {
                return Bundler$$ExternalSyntheticOutline0.m("Text(text=", this.text, ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class TextVariants extends Content {
            private final String logName;
            private final List<String> textVariants;

            public TextVariants(List<String> list) {
                this.textVariants = list;
                this.logName = MessageTemplateData$$ExternalSyntheticOutline0.m("TextVariants(", list, ")");
            }

            public final List<String> component1() {
                return this.textVariants;
            }

            public final TextVariants copy(List<String> list) {
                return new TextVariants(list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof TextVariants) && Intrinsics.areEqual(this.textVariants, ((TextVariants) obj).textVariants);
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content
            public String getLogName() {
                return this.logName;
            }

            public final List<String> getTextVariants() {
                return this.textVariants;
            }

            public final int hashCode() {
                return this.textVariants.hashCode();
            }

            public String toString() {
                return MessageTemplateData$$ExternalSyntheticOutline0.m("TextVariants(textVariants=", this.textVariants, ")");
            }
        }

        public abstract String getLogName();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class Timer extends Content {
            private final Format format;
            private final String logName;
            private final SystemClock timeSource;
            private final Chronometer value;

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Format {
                public static final /* synthetic */ EnumEntries $ENTRIES;
                public static final /* synthetic */ Format[] $VALUES;
                public static final Format ADAPTIVE;
                public static final Format CHRONOMETER;

                static {
                    Format format = new Format("CHRONOMETER", 0);
                    CHRONOMETER = format;
                    Format format2 = new Format("ADAPTIVE", 1);
                    ADAPTIVE = format2;
                    Format[] formatArr = {format, format2};
                    $VALUES = formatArr;
                    $ENTRIES = EnumEntriesKt.enumEntries(formatArr);
                }

                public static EnumEntries getEntries() {
                    return $ENTRIES;
                }

                public static Format valueOf(String str) {
                    return (Format) Enum.valueOf(Format.class, str);
                }

                public static Format[] values() {
                    return (Format[]) $VALUES.clone();
                }
            }

            public Timer(Chronometer chronometer, Format format, SystemClock systemClock) {
                this.value = chronometer;
                this.format = format;
                this.timeSource = systemClock;
                this.logName = "Timer(value=" + chronometer + " format=" + format + ")";
            }

            public final Chronometer component1() {
                return this.value;
            }

            public final Format component2() {
                return this.format;
            }

            public final SystemClock component3() {
                return this.timeSource;
            }

            public final Timer copy(Chronometer chronometer, Format format, SystemClock systemClock) {
                return new Timer(chronometer, format, systemClock);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Timer)) {
                    return false;
                }
                Timer timer = (Timer) obj;
                return Intrinsics.areEqual(this.value, timer.value) && this.format == timer.format && Intrinsics.areEqual(this.timeSource, timer.timeSource);
            }

            public final Format getFormat() {
                return this.format;
            }

            @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Content
            public String getLogName() {
                return this.logName;
            }

            public final SystemClock getTimeSource() {
                return this.timeSource;
            }

            public final Chronometer getValue() {
                return this.value;
            }

            public final int hashCode() {
                return this.timeSource.hashCode() + ((this.format.hashCode() + (this.value.hashCode() * 31)) * 31);
            }

            public String toString() {
                return "Timer(value=" + this.value + ", format=" + this.format + ", timeSource=" + this.timeSource + ")";
            }

            public /* synthetic */ Timer(Chronometer.Running running, SystemClock systemClock) {
                this(running, Format.CHRONOMETER, systemClock);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Active extends OngoingActivityChipModel {
        private ChipCardModel chipCardModel;
        private final ClickBehavior clickBehavior;
        private final ColorsModel colors;
        private final Content content;
        private final DecorativeIcon decorativeIcon;
        private final ChipIcon icon;
        private final InstanceId instanceId;
        public final boolean isHidden;
        public final boolean isImportantForPrivacy;
        public final boolean isScreenShareNotification;
        private final String key;
        private final String managingPackageName;
        private final String notificationKey;
        public final boolean shouldAnimate;
        private final TransitionManager transitionManager;

        public Active(String str, String str2, boolean z, String str3, boolean z2, ChipIcon chipIcon, Content content, ColorsModel colorsModel, ClickBehavior clickBehavior, TransitionManager transitionManager, boolean z3, boolean z4, DecorativeIcon decorativeIcon, InstanceId instanceId) {
            this.key = str;
            this.notificationKey = str2;
            this.isScreenShareNotification = z;
            this.managingPackageName = str3;
            this.isImportantForPrivacy = z2;
            this.icon = chipIcon;
            this.content = content;
            this.colors = colorsModel;
            this.clickBehavior = clickBehavior;
            this.transitionManager = transitionManager;
            this.isHidden = z3;
            this.shouldAnimate = z4;
            this.decorativeIcon = decorativeIcon;
            this.instanceId = instanceId;
            if (Intrinsics.areEqual(content, Content.IconOnly.INSTANCE) && chipIcon == null) {
                Path$$ExternalSyntheticBUOutline0.m("Cannot use Content.IconOnly with a null icon");
                throw null;
            }
            if (content instanceof Content.Countdown) {
                if (chipIcon != null) {
                    Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                    throw null;
                }
                if (clickBehavior instanceof ClickBehavior.None) {
                    return;
                }
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                throw null;
            }
        }

        public final String component1() {
            return this.key;
        }

        public final TransitionManager component10() {
            return this.transitionManager;
        }

        public final DecorativeIcon component13() {
            return this.decorativeIcon;
        }

        public final InstanceId component14() {
            return this.instanceId;
        }

        public final String component2() {
            return this.notificationKey;
        }

        public final String component4() {
            return this.managingPackageName;
        }

        public final ChipIcon component6() {
            return this.icon;
        }

        public final Content component7() {
            return this.content;
        }

        public final ColorsModel component8() {
            return this.colors;
        }

        public final ClickBehavior component9() {
            return this.clickBehavior;
        }

        public final Active copy(String str, String str2, boolean z, String str3, boolean z2, ChipIcon chipIcon, Content content, ColorsModel colorsModel, ClickBehavior clickBehavior, TransitionManager transitionManager, boolean z3, boolean z4, DecorativeIcon decorativeIcon, InstanceId instanceId) {
            return new Active(str, str2, z, str3, z2, chipIcon, content, colorsModel, clickBehavior, transitionManager, z3, z4, decorativeIcon, instanceId);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return Intrinsics.areEqual(this.key, active.key) && Intrinsics.areEqual(this.notificationKey, active.notificationKey) && this.isScreenShareNotification == active.isScreenShareNotification && Intrinsics.areEqual(this.managingPackageName, active.managingPackageName) && this.isImportantForPrivacy == active.isImportantForPrivacy && Intrinsics.areEqual(this.icon, active.icon) && Intrinsics.areEqual(this.content, active.content) && Intrinsics.areEqual(this.colors, active.colors) && Intrinsics.areEqual(this.clickBehavior, active.clickBehavior) && Intrinsics.areEqual(this.transitionManager, active.transitionManager) && this.isHidden == active.isHidden && this.shouldAnimate == active.shouldAnimate && Intrinsics.areEqual(this.decorativeIcon, active.decorativeIcon) && Intrinsics.areEqual(this.instanceId, active.instanceId);
        }

        public final ChipCardModel getChipCardModel() {
            return this.chipCardModel;
        }

        public final ClickBehavior getClickBehavior() {
            return this.clickBehavior;
        }

        public final ColorsModel getColors() {
            return this.colors;
        }

        public final Content getContent() {
            return this.content;
        }

        public final DecorativeIcon getDecorativeIcon() {
            return this.decorativeIcon;
        }

        public final ChipIcon getIcon() {
            return this.icon;
        }

        public final InstanceId getInstanceId() {
            return this.instanceId;
        }

        public final String getKey() {
            return this.key;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel
        public String getLogName() {
            return CursorUtil$$ExternalSyntheticOutline0.m("Active(key=", this.key, ").", this.content.getLogName());
        }

        public final String getManagingPackageName() {
            return this.managingPackageName;
        }

        public final String getNotificationKey() {
            return this.notificationKey;
        }

        public final boolean getShouldAnimate() {
            return this.shouldAnimate;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel
        public TransitionManager getTransitionManager() {
            return this.transitionManager;
        }

        public final int hashCode() {
            int iHashCode = this.key.hashCode() * 31;
            String str = this.notificationKey;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.isScreenShareNotification);
            String str2 = this.managingPackageName;
            int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iM + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isImportantForPrivacy);
            ChipIcon chipIcon = this.icon;
            int iHashCode2 = (this.clickBehavior.hashCode() + ((this.colors.hashCode() + ((this.content.hashCode() + ((iM2 + (chipIcon == null ? 0 : chipIcon.hashCode())) * 31)) * 31)) * 31)) * 31;
            TransitionManager transitionManager = this.transitionManager;
            int iM3 = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode2 + (transitionManager == null ? 0 : transitionManager.hashCode())) * 31, 31, this.isHidden), 31, this.shouldAnimate);
            DecorativeIcon decorativeIcon = this.decorativeIcon;
            int iHashCode3 = (iM3 + (decorativeIcon == null ? 0 : decorativeIcon.hashCode())) * 31;
            InstanceId instanceId = this.instanceId;
            return iHashCode3 + (instanceId != null ? instanceId.hashCode() : 0);
        }

        public final void setChipCardModel(ChipCardModel chipCardModel) {
            this.chipCardModel = chipCardModel;
        }

        public String toString() {
            String str = this.key;
            String str2 = this.notificationKey;
            String str3 = this.managingPackageName;
            ChipIcon chipIcon = this.icon;
            Content content = this.content;
            ColorsModel colorsModel = this.colors;
            ClickBehavior clickBehavior = this.clickBehavior;
            TransitionManager transitionManager = this.transitionManager;
            DecorativeIcon decorativeIcon = this.decorativeIcon;
            InstanceId instanceId = this.instanceId;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Active(key=", str, ", notificationKey=", str2, ", isScreenShareNotification=");
            DeviceItem$$ExternalSyntheticOutline0.m(", managingPackageName=", str3, ", isImportantForPrivacy=", sbM, this.isScreenShareNotification);
            sbM.append(this.isImportantForPrivacy);
            sbM.append(", icon=");
            sbM.append(chipIcon);
            sbM.append(", content=");
            sbM.append(content);
            sbM.append(", colors=");
            sbM.append(colorsModel);
            sbM.append(", clickBehavior=");
            sbM.append(clickBehavior);
            sbM.append(", transitionManager=");
            sbM.append(transitionManager);
            sbM.append(", isHidden=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", shouldAnimate=", ", decorativeIcon=", sbM, this.isHidden, this.shouldAnimate);
            sbM.append(decorativeIcon);
            sbM.append(", instanceId=");
            sbM.append(instanceId);
            sbM.append(")");
            return sbM.toString();
        }

        public /* synthetic */ Active(String str, String str2, boolean z, String str3, boolean z2, ChipIcon chipIcon, Content content, ColorsModel colorsModel, ClickBehavior clickBehavior, TransitionManager transitionManager, boolean z3, InstanceId instanceId, int i) {
            this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z2, chipIcon, content, colorsModel, clickBehavior, (i & 512) != 0 ? null : transitionManager, (i & 1024) != 0 ? false : z3, true, null, instanceId);
        }
    }
}

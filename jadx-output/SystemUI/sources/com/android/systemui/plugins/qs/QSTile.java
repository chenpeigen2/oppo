package com.android.systemui.plugins.qs;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.metrics.LogMaker;
import android.text.TextUtils;
import com.android.internal.logging.InstanceId;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.annotations.Dependencies;
import com.android.systemui.plugins.annotations.DependsOn;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Dependencies({@DependsOn(target = Callback.class), @DependsOn(target = Icon.class), @DependsOn(target = State.class)})
@ProvidesInterface(version = 5)
/* loaded from: classes3.dex */
public interface QSTile {
    public static final int VERSION = 5;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ProvidesInterface(version = 1)
    /* loaded from: classes2.dex */
    public class AdapterState extends State {
        public static final int VERSION = 1;
        public boolean forceExpandIcon;
        public boolean value;

        @Override // com.android.systemui.plugins.qs.QSTile.State
        public State copy() {
            AdapterState adapterState = new AdapterState();
            copyTo(adapterState);
            return adapterState;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.State
        public boolean copyTo(State state) {
            AdapterState adapterState = (AdapterState) state;
            boolean z = (!super.copyTo(state) && adapterState.value == this.value && adapterState.forceExpandIcon == this.forceExpandIcon) ? false : true;
            adapterState.value = this.value;
            adapterState.forceExpandIcon = this.forceExpandIcon;
            return z;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.State
        public StringBuilder toStringBuilder() {
            StringBuilder stringBuilder = super.toStringBuilder();
            stringBuilder.insert(stringBuilder.length() - 1, ",value=" + this.value);
            stringBuilder.insert(stringBuilder.length() + (-1), ",forceExpandIcon=" + this.forceExpandIcon);
            return stringBuilder;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ProvidesInterface(version = 1)
    /* loaded from: classes2.dex */
    public class BooleanState extends AdapterState {
        public static final int VERSION = 1;

        @Override // com.android.systemui.plugins.qs.QSTile.AdapterState, com.android.systemui.plugins.qs.QSTile.State
        public State copy() {
            BooleanState booleanState = new BooleanState();
            copyTo(booleanState);
            return booleanState;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ProvidesInterface(version = 2)
    public interface Callback {
        public static final int VERSION = 2;

        void onStateChanged(State state);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ProvidesInterface(version = 1)
    /* loaded from: classes2.dex */
    public abstract class Icon {
        public static final int VERSION = 1;

        public abstract Drawable getDrawable(Context context);

        public Drawable getInvisibleDrawable(Context context) {
            return getDrawable(context);
        }

        public int getPadding() {
            return 0;
        }

        public int hashCode() {
            return Icon.class.hashCode();
        }

        public String toString() {
            return "Icon";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ProvidesInterface(version = 1)
    /* loaded from: classes2.dex */
    public class State {
        public static final int DEFAULT_ICON_COLOR = Color.parseColor("#0066FF");
        public static final int DEFAULT_STATE = 2;
        public static final int STATE_ON_INOPERABLE = 101;
        public static final int VERSION = 1;
        public CharSequence contentDescription;
        public boolean disabledByPolicy;
        public CharSequence dualLabelContentDescription;
        public String expandedAccessibilityClassName;
        public Icon icon;
        public Supplier<Icon> iconSupplier;
        public CharSequence importantLabel;
        public CharSequence label;
        public CharSequence secondaryLabel;
        public Drawable sideViewCustomDrawable;
        public String spec;
        public CharSequence stateDescription;
        public int state = 2;
        public boolean dualTarget = false;
        public boolean isTransient = false;
        public boolean handlesLongClick = true;
        public boolean handlesSecondaryClick = false;
        public String lottiePrefix = "";
        public int lottieSupport = 0;
        public CharSequence labelDesc = "";
        public int colorfulConfig = DEFAULT_ICON_COLOR;
        public boolean toggleable = false;
        public TileTipsData functionName = new TileTipsData("", null);
        public int threeStageMode = 0;
        public boolean pendingClick = false;
        public Object uiState = null;
        public Object fwState = null;

        public State copy() {
            State state = new State();
            copyTo(state);
            return state;
        }

        public boolean copyTo(State state) {
            if (state == null) {
                Path$$ExternalSyntheticBUOutline0.m$1();
                return false;
            }
            if (!state.getClass().equals(getClass())) {
                Path$$ExternalSyntheticBUOutline0.m$1();
                return false;
            }
            boolean z = (Objects.equals(state.spec, this.spec) && Objects.equals(state.icon, this.icon) && Objects.equals(state.iconSupplier, this.iconSupplier) && Objects.equals(state.label, this.label) && Objects.equals(state.secondaryLabel, this.secondaryLabel) && Objects.equals(state.contentDescription, this.contentDescription) && Objects.equals(state.stateDescription, this.stateDescription) && Objects.equals(state.dualLabelContentDescription, this.dualLabelContentDescription) && Objects.equals(state.expandedAccessibilityClassName, this.expandedAccessibilityClassName) && Boolean.valueOf(state.disabledByPolicy).equals(Boolean.valueOf(this.disabledByPolicy)) && Integer.valueOf(state.state).equals(Integer.valueOf(this.state)) && Boolean.valueOf(state.isTransient).equals(Boolean.valueOf(this.isTransient)) && Boolean.valueOf(state.dualTarget).equals(Boolean.valueOf(this.dualTarget)) && Boolean.valueOf(state.handlesLongClick).equals(Boolean.valueOf(this.handlesLongClick)) && Boolean.valueOf(state.handlesSecondaryClick).equals(Boolean.valueOf(this.handlesSecondaryClick)) && Objects.equals(state.lottiePrefix, this.lottiePrefix) && Integer.valueOf(state.lottieSupport).equals(Integer.valueOf(this.lottieSupport)) && Integer.valueOf(state.colorfulConfig).equals(Integer.valueOf(this.colorfulConfig)) && Objects.equals(state.labelDesc, this.labelDesc) && Objects.equals(state.importantLabel, this.importantLabel) && Boolean.valueOf(state.toggleable).equals(Boolean.valueOf(this.toggleable)) && Objects.equals(state.functionName, this.functionName) && Integer.valueOf(state.threeStageMode).equals(Integer.valueOf(this.threeStageMode)) && Objects.equals(state.sideViewCustomDrawable, this.sideViewCustomDrawable)) ? false : true;
            state.spec = this.spec;
            state.icon = this.icon;
            state.iconSupplier = this.iconSupplier;
            state.label = this.label;
            state.secondaryLabel = this.secondaryLabel;
            state.contentDescription = this.contentDescription;
            state.stateDescription = this.stateDescription;
            state.dualLabelContentDescription = this.dualLabelContentDescription;
            state.expandedAccessibilityClassName = this.expandedAccessibilityClassName;
            state.disabledByPolicy = this.disabledByPolicy;
            state.state = this.state;
            state.dualTarget = this.dualTarget;
            state.isTransient = this.isTransient;
            state.handlesLongClick = this.handlesLongClick;
            state.handlesSecondaryClick = this.handlesSecondaryClick;
            state.sideViewCustomDrawable = this.sideViewCustomDrawable;
            state.lottiePrefix = this.lottiePrefix;
            state.lottieSupport = this.lottieSupport;
            state.colorfulConfig = this.colorfulConfig;
            state.labelDesc = this.labelDesc;
            state.importantLabel = this.importantLabel;
            state.toggleable = this.toggleable;
            state.functionName = this.functionName;
            state.threeStageMode = this.threeStageMode;
            return z;
        }

        public CharSequence getSecondaryLabel(CharSequence charSequence) {
            CharSequence charSequence2 = this.secondaryLabel;
            return TextUtils.isEmpty(charSequence2) ? charSequence : charSequence2;
        }

        public CharSequence getStateText(int i, Resources resources) {
            return (this.state == 0 || (this instanceof BooleanState)) ? resources.getStringArray(i)[this.state] : "";
        }

        public String toString() {
            return toStringBuilder().toString();
        }

        public StringBuilder toStringBuilder() {
            StringBuilder sb = new StringBuilder(getClass().getSimpleName());
            sb.append("[spec=");
            sb.append(this.spec);
            sb.append(",icon=");
            sb.append(this.icon);
            sb.append(",iconSupplier=");
            sb.append(this.iconSupplier);
            sb.append(",label=");
            sb.append(LogUtil.getLogSafeMessage(this.label, 1, 1));
            sb.append(",importantLabel=");
            sb.append(this.importantLabel);
            sb.append(",secondaryLabel=");
            sb.append(this.secondaryLabel);
            sb.append(",contentDescription=");
            sb.append(LogUtil.getLogSafeMessage(this.contentDescription, 1, 1));
            sb.append(",stateDescription=");
            sb.append(this.stateDescription);
            sb.append(",dualLabelContentDescription=");
            sb.append(this.dualLabelContentDescription);
            sb.append(",expandedAccessibilityClassName=");
            sb.append(this.expandedAccessibilityClassName);
            sb.append(",disabledByPolicy=");
            sb.append(this.disabledByPolicy);
            sb.append(",dualTarget=");
            sb.append(this.dualTarget);
            sb.append(",isTransient=");
            sb.append(this.isTransient);
            sb.append(",handlesSecondaryClick=");
            sb.append(this.handlesSecondaryClick);
            sb.append(",state=");
            sb.append(this.state);
            sb.append(",sideViewCustomDrawable=");
            sb.append(this.sideViewCustomDrawable);
            sb.append(",lottiePrefix=");
            sb.append(this.lottiePrefix);
            sb.append(",lottieSupport=");
            sb.append(Integer.toHexString(this.lottieSupport));
            sb.append(",colorfulConfig=");
            sb.append(Integer.toHexString(this.colorfulConfig));
            sb.append(",labelDesc=");
            sb.append(this.labelDesc);
            sb.append(", canTips=");
            sb.append(this.toggleable);
            sb.append(']');
            return sb;
        }
    }

    void addCallback(Callback callback);

    @Deprecated
    default void clearState() {
    }

    void click(Expandable expandable);

    void destroy();

    int getCurrentTileUser();

    default Icon getDefaultIcon() {
        return null;
    }

    default boolean getDetailsViewModel(Consumer<TileDetailsViewModel> consumer) {
        TileDetailsViewModel detailsViewModel = getDetailsViewModel();
        consumer.accept(detailsViewModel);
        return detailsViewModel != null;
    }

    InstanceId getInstanceId();

    @Deprecated
    int getMetricsCategory();

    default String getMetricsSpec() {
        return getClass().getSimpleName();
    }

    default Object getNextUiState(Expandable expandable) {
        return null;
    }

    State getState();

    default Supplier<Icon> getTileIconSupplier() {
        return null;
    }

    CharSequence getTileLabel();

    String getTileSpec();

    default boolean handleUserOperation(Object obj) {
        return false;
    }

    boolean isAvailable();

    boolean isDestroyed();

    boolean isListening();

    default boolean isTileReady() {
        return false;
    }

    void longClick(Expandable expandable);

    default LogMaker populate(LogMaker logMaker) {
        return logMaker;
    }

    void preloadForSecondaryClick(Expandable expandable);

    void refreshState();

    void releasePreloadedForSecondaryClick(Expandable expandable);

    void removeCallback(Callback callback);

    void removeCallbacks();

    void secondaryClick(Expandable expandable);

    void setDetailListening(boolean z);

    void setListening(Object obj, boolean z);

    void setTileSpec(String str);

    void userSwitch(int i);

    default TileDetailsViewModel getDetailsViewModel() {
        return null;
    }
}

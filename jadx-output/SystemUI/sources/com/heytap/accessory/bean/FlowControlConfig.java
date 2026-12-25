package com.heytap.accessory.bean;

import android.os.Bundle;
import com.heytap.accessory.logging.SdkLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlowControlConfig {
    private static final int DEFAULT_MAX_WINDOW_SIZE = 3000000;
    private static final String KEY_CHANNEL_TYPE = "key_ban_channel_type";
    private static final String KEY_MAX_WINDOW_SIZE = "key_max_window_size";
    private static final String KEY_SYMBOL = "key_symbol";
    private static final String KEY_TC_DELAY_TIME = "key_tc_delay_time";
    private static final String KEY_TC_STRATEGY = "key_tc_strategy";
    private static final String KEY_TC_SWITCH = "key_tc_switch";
    private static final String KEY_TRANSPORT_TYPE = "key_ban_transport_type";
    public static final int STRATEGY_AUTO = 0;
    public static final int STRATEGY_NONE = -1;
    public static final int STRATEGY_SEND_ADDITION_SIZE = 2;
    public static final int STRATEGY_SEND_ADDITION_SIZE_LAZY = 1;
    private static final String TAG = "[TCTrack]FlowControlConfig";
    private static final String VALUE_SYMBOL = "FlowControlConfig";
    private final Map<Integer, Boolean> mChannelTypeEnableMap;
    private final boolean mEnable;
    private final int mHandleMsgTime;
    private int mMaxWindowSize;
    private final int mStrategy;
    private final Map<Integer, Boolean> mTransportTypeEnableMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.heytap.accessory.bean.FlowControlConfig$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$heytap$accessory$bean$FlowControlConfig$Strategy;

        static {
            int[] iArr = new int[Strategy.values().length];
            $SwitchMap$com$heytap$accessory$bean$FlowControlConfig$Strategy = iArr;
            try {
                iArr[Strategy.STRATEGY_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$heytap$accessory$bean$FlowControlConfig$Strategy[Strategy.STRATEGY_AUTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$heytap$accessory$bean$FlowControlConfig$Strategy[Strategy.STRATEGY_SEND_ADDITION_SIZE_LAZY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$heytap$accessory$bean$FlowControlConfig$Strategy[Strategy.STRATEGY_SEND_ADDITION_SIZE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        private boolean mEnable;
        private int mHandleMsgTime;
        private int mStrategy;
        private int mMaxWindowSize = FlowControlConfig.DEFAULT_MAX_WINDOW_SIZE;
        private final Map<Integer, Boolean> mTransportTypeEnableMap = new HashMap();
        private final Map<Integer, Boolean> mChannelTypeEnableMap = new HashMap();

        public Builder() {
            enableStream(true).enableFile(true).enableWifiLan(false).enableWifi(false).enableBt(true).enableBle(true);
        }

        public FlowControlConfig create() {
            return new FlowControlConfig(this.mEnable, this.mMaxWindowSize, this.mStrategy, this.mHandleMsgTime, this.mTransportTypeEnableMap, this.mChannelTypeEnableMap, null);
        }

        public Builder enableBle(boolean z) {
            this.mTransportTypeEnableMap.put(4, Boolean.valueOf(z));
            return this;
        }

        public Builder enableBt(boolean z) {
            this.mTransportTypeEnableMap.put(2, Boolean.valueOf(z));
            return this;
        }

        public Builder enableChannelType(int i, boolean z) {
            this.mChannelTypeEnableMap.put(Integer.valueOf(i), Boolean.valueOf(z));
            return this;
        }

        public Builder enableFile(boolean z) {
            this.mChannelTypeEnableMap.put(0, Boolean.valueOf(z));
            return this;
        }

        public Builder enableStream(boolean z) {
            this.mChannelTypeEnableMap.put(2, Boolean.valueOf(z));
            return this;
        }

        public Builder enableTransport(int i, boolean z) {
            this.mTransportTypeEnableMap.put(Integer.valueOf(i), Boolean.valueOf(z));
            return this;
        }

        public Builder enableWifi(boolean z) {
            this.mTransportTypeEnableMap.put(1, Boolean.valueOf(z));
            return this;
        }

        public Builder enableWifiLan(boolean z) {
            this.mTransportTypeEnableMap.put(8, Boolean.valueOf(z));
            return this;
        }

        public Builder setEnable(boolean z) {
            this.mEnable = z;
            return this;
        }

        public Builder setHandleMsgTime(int i) {
            this.mHandleMsgTime = i;
            if (i > 0) {
                this.mHandleMsgTime = 0;
                SdkLog.i(FlowControlConfig.TAG, "setHandleMsgTime is a method just for test. reset to 0");
            }
            return this;
        }

        public Builder setMaxWindowSize(int i) {
            this.mMaxWindowSize = i;
            return this;
        }

        public Builder setStrategy(Strategy strategy) {
            int i = AnonymousClass1.$SwitchMap$com$heytap$accessory$bean$FlowControlConfig$Strategy[strategy.ordinal()];
            if (i == 1) {
                this.mStrategy = -1;
                return this;
            }
            if (i == 2) {
                this.mStrategy = 0;
                return this;
            }
            if (i == 3) {
                this.mStrategy = 1;
                return this;
            }
            if (i == 4) {
                this.mStrategy = 2;
                return this;
            }
            SdkLog.w(FlowControlConfig.TAG, "set FlowControlStrategy failed, unknown strategy:" + strategy);
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum Strategy {
        STRATEGY_NONE,
        STRATEGY_AUTO,
        STRATEGY_SEND_ADDITION_SIZE_LAZY,
        STRATEGY_SEND_ADDITION_SIZE
    }

    private FlowControlConfig(boolean z, int i, int i2, int i3, Map<Integer, Boolean> map, Map<Integer, Boolean> map2) {
        this.mEnable = z;
        this.mMaxWindowSize = i;
        this.mStrategy = i2;
        this.mHandleMsgTime = i3;
        this.mTransportTypeEnableMap = map;
        this.mChannelTypeEnableMap = map2;
    }

    public static FlowControlConfig createFromBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return new FlowControlConfig(bundle.getBoolean(KEY_TC_SWITCH), bundle.getInt(KEY_MAX_WINDOW_SIZE), bundle.getInt(KEY_TC_STRATEGY), bundle.getInt(KEY_TC_DELAY_TIME), toTransportEnableMap(bundle.getIntegerArrayList(KEY_TRANSPORT_TYPE)), toChannelEnableMap(bundle.getIntegerArrayList(KEY_CHANNEL_TYPE)));
    }

    public static boolean isFlowControlConfig(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return VALUE_SYMBOL.equals(bundle.get(KEY_SYMBOL));
    }

    private static Map<Integer, Boolean> toChannelEnableMap(List<Integer> list) {
        HashMap map = new HashMap();
        if (list == null) {
            return map;
        }
        map.put(0, Boolean.valueOf(!list.contains(0)));
        map.put(2, Boolean.valueOf(!list.contains(2)));
        return map;
    }

    private ArrayList<Integer> toDisableList(Map<Integer, Boolean> map) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (Integer num : map.keySet()) {
            if (num != null && Boolean.FALSE.equals(map.get(num))) {
                arrayList.add(num);
            }
        }
        return arrayList;
    }

    private static Map<Integer, Boolean> toTransportEnableMap(List<Integer> list) {
        HashMap map = new HashMap();
        if (list == null) {
            return map;
        }
        map.put(1, Boolean.valueOf(!list.contains(1)));
        map.put(8, Boolean.valueOf(!list.contains(8)));
        map.put(4, Boolean.valueOf(!list.contains(4)));
        map.put(2, Boolean.valueOf(!list.contains(2)));
        return map;
    }

    public Bundle getBundle() {
        Bundle bundleM = FlowControlConfig$$ExternalSyntheticOutline0.m(KEY_SYMBOL, VALUE_SYMBOL);
        bundleM.putInt(KEY_TC_DELAY_TIME, this.mHandleMsgTime);
        bundleM.putBoolean(KEY_TC_SWITCH, this.mEnable);
        bundleM.putInt(KEY_TC_STRATEGY, this.mStrategy);
        bundleM.putInt(KEY_MAX_WINDOW_SIZE, this.mMaxWindowSize);
        bundleM.putIntegerArrayList(KEY_TRANSPORT_TYPE, toDisableList(this.mTransportTypeEnableMap));
        bundleM.putIntegerArrayList(KEY_CHANNEL_TYPE, toDisableList(this.mChannelTypeEnableMap));
        return bundleM;
    }

    public int getHandleMsgTime() {
        return this.mHandleMsgTime;
    }

    public int getMaxWindowSize() {
        return this.mMaxWindowSize;
    }

    public int getStrategy() {
        return this.mStrategy;
    }

    public boolean isChannelTypeEnable(int i) {
        Boolean bool = this.mChannelTypeEnableMap.get(Integer.valueOf(i));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isEnable() {
        return this.mEnable;
    }

    public boolean isTransportTypeEnable(int i) {
        Boolean bool = this.mTransportTypeEnableMap.get(Integer.valueOf(i));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public String toString() {
        return "TrafficControlConfig{mHandleMsgTime=" + this.mHandleMsgTime + ", mEnable=" + this.mEnable + ", mStrategy=" + this.mStrategy + ", mMaxWindowSize=" + this.mMaxWindowSize + ", TransportEnable=" + this.mTransportTypeEnableMap + ", ChannelEnable=" + this.mChannelTypeEnableMap + '}';
    }

    public /* synthetic */ FlowControlConfig(boolean z, int i, int i2, int i3, Map map, Map map2, AnonymousClass1 anonymousClass1) {
        this(z, i, i2, i3, map, map2);
    }
}

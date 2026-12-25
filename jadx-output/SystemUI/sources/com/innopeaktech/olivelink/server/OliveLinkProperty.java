package com.innopeaktech.olivelink.server;

import android.graphics.Color;
import com.android.systemui.brightness.data.repository.ScreenBrightnessDisplayManagerRepository;
import com.android.systemui.recordissue.IssueRecordingState;
import com.innopeaktech.olivelink.server.NativeLib;
import com.innopeaktech.olivelink.server.OliveLink;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NotImplementedError;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OliveLinkProperty {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class Base<T> {
        private Long handle_;
        private final String name_;
        private final OliveLinkServer server_;
        private NativeLib.PropertyChangeCallback valueChangedCallback_;
        private final KClass valueClass_;
        private T value_;
        private final ReentrantLock valueLock_ = new ReentrantLock();
        private final ArrayList<Listener> listeners_ = new ArrayList<>();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public final class Listener {
            private Object context;
            private OliveLink.ValueChangeListener handler;

            public Listener(Object obj, OliveLink.ValueChangeListener valueChangeListener) {
                this.context = obj;
                this.handler = valueChangeListener;
            }

            public final Object getContext() {
                return this.context;
            }

            public final OliveLink.ValueChangeListener getHandler() {
                return this.handler;
            }

            public final void setContext(Object obj) {
                this.context = obj;
            }

            public final void setHandler(OliveLink.ValueChangeListener valueChangeListener) {
                this.handler = valueChangeListener;
            }
        }

        public Base(OliveLinkServer oliveLinkServer, UUID uuid, PropertyType propertyType, int i, String str, String str2, JSONObject jSONObject, T t, KClass kClass) {
            this.value_ = t;
            this.valueClass_ = kClass;
            this.server_ = oliveLinkServer;
            this.name_ = str;
            if (oliveLinkServer != null) {
                this.valueChangedCallback_ = new NativeLib.PropertyChangeCallback(this) { // from class: com.innopeaktech.olivelink.server.OliveLinkProperty.Base.1
                    final /* synthetic */ Base<Object> this$0;

                    {
                        this.this$0 = this;
                    }

                    @Override // com.innopeaktech.olivelink.server.NativeLib.PropertyChangeCallback
                    public void onPropertyChange(long j, long j2, byte[] bArr) {
                        try {
                            this.this$0.onNativeValueChanged(j, j2, bArr);
                        } catch (Exception e) {
                            NativeLib.INSTANCE.loge("Failed to process native value update: " + e.getMessage());
                        }
                    }
                };
                NativeLib nativeLib = NativeLib.INSTANCE;
                oliveLinkServer.getClass();
                this.handle_ = Long.valueOf(nativeLib.createProperty(oliveLinkServer.handle(), uuid, propertyType.ordinal(), i, str, generateFullMeta(str2, jSONObject), this.valueChangedCallback_));
            } else {
                this.handle_ = 0L;
            }
            internalSet(t, false, "constructor");
            if (this.handle_ != null) {
                NativeLib nativeLib2 = NativeLib.INSTANCE;
                oliveLinkServer.getClass();
                long jHandle = oliveLinkServer.handle();
                Long l = this.handle_;
                l.getClass();
                nativeLib2.loadPropertyValue(jHandle, l.longValue());
            }
        }

        private final String generateFullMeta(String str, JSONObject jSONObject) {
            try {
                return jSONObject.put("desc", str).toString();
            } catch (Exception e) {
                NativeLib.INSTANCE.loge("Failed to generate full meta: " + e.getMessage());
                return "";
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onNativeValueChanged(long j, long j2, byte[] bArr) {
            NativeLib.INSTANCE.logd("Property " + this.name_ + " changed from native callback");
            OliveLinkServer oliveLinkServer = this.server_;
            oliveLinkServer.getClass();
            oliveLinkServer.handle();
            Long l = this.handle_;
            if (l != null) {
                int i = (j2 > l.longValue() ? 1 : (j2 == l.longValue() ? 0 : -1));
            }
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(bArr.length).order(ByteOrder.nativeOrder());
            for (byte b : bArr) {
                byteBufferOrder.put(b);
            }
            byteBufferOrder.position(0);
            int length = bArr.length / 8;
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < length; i2++) {
                arrayList.add(Double.valueOf(byteBufferOrder.getDouble()));
            }
            internalSet(fromNativeValue(CollectionsKt___CollectionsKt.toDoubleArray(arrayList), this.valueClass_), true, "native");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void doRegisterChangeListener(Object obj, OliveLink.ValueChangeListener valueChangeListener) {
            Listener listener = new Listener(obj, valueChangeListener);
            listener.setContext(obj);
            listener.setHandler(valueChangeListener);
            this.listeners_.add(listener);
            try {
                listener.getHandler().onValueChanged(obj, (OliveLink.Property) this);
            } catch (Exception e) {
                NativeLib.INSTANCE.loge("The new event handler throws exception: " + e);
            }
        }

        public final void finalize() {
            Long l = this.handle_;
            if (l != null && 0 == l.longValue()) {
                return;
            }
            NativeLib nativeLib = NativeLib.INSTANCE;
            OliveLinkServer oliveLinkServer = this.server_;
            oliveLinkServer.getClass();
            long jHandle = oliveLinkServer.handle();
            Long l2 = this.handle_;
            l2.getClass();
            nativeLib.destroyProperty(jHandle, l2.longValue());
            this.handle_ = 0L;
        }

        public abstract T fromNativeValue(double[] dArr, KClass kClass);

        public final String getName_() {
            return this.name_;
        }

        public final ReentrantLock getValueLock_() {
            return this.valueLock_;
        }

        public final T getValue_() {
            return this.value_;
        }

        public final T internalGet() {
            this.valueLock_.lock();
            try {
                return this.value_;
            } finally {
                this.valueLock_.unlock();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void internalSet(T t, boolean z, String str) {
            this.valueLock_.lock();
            if (z) {
                try {
                    if (Intrinsics.areEqual(this.value_, t)) {
                        this.valueLock_.unlock();
                        return;
                    }
                } catch (Throwable th) {
                    this.valueLock_.unlock();
                    throw th;
                }
            }
            NativeLib.INSTANCE.logd("Property value update from " + str + IssueRecordingState.TAG_TITLE_DELIMITER + t);
            this.value_ = t;
            this.valueLock_.unlock();
            try {
                ArrayList<Listener> arrayList = this.listeners_;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Listener listener = arrayList.get(i);
                    i++;
                    Listener listener2 = listener;
                    listener2.getHandler().onValueChanged(listener2.getContext(), (OliveLink.Property) this);
                }
                OliveLinkServer oliveLinkServer = this.server_;
                if (oliveLinkServer != null) {
                    oliveLinkServer.onPropertyValueChanged((OliveLink.Property) this);
                }
                Long l = this.handle_;
                if (l != null && 0 == l.longValue()) {
                    return;
                }
                double[] nativeValue = toNativeValue(t);
                ByteBuffer byteBufferOrder = ByteBuffer.allocate(nativeValue.length * 8).order(ByteOrder.nativeOrder());
                for (double d : nativeValue) {
                    byteBufferOrder.putDouble(d);
                }
                byte[] bArrArray = byteBufferOrder.array();
                String str2 = String.format("pack \"" + t + "\" to byte array: [", Arrays.copyOf(new Object[0], 0));
                bArrArray.getClass();
                for (byte b : bArrArray) {
                    str2 = str2 + ((int) b) + ", ";
                }
                NativeLib nativeLib = NativeLib.INSTANCE;
                nativeLib.logd(str2 + ']');
                OliveLinkServer oliveLinkServer2 = this.server_;
                oliveLinkServer2.getClass();
                long jHandle = oliveLinkServer2.handle();
                Long l2 = this.handle_;
                l2.getClass();
                nativeLib.setPropertyValue(jHandle, l2.longValue(), bArrArray);
            } catch (Exception e) {
                NativeLib.INSTANCE.loge(e.toString());
            }
        }

        public final void setValue_(T t) {
            this.value_ = t;
        }

        public abstract double[] toNativeValue(T t);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CubicBezier extends FixedSizeVectorBase<Float> implements OliveLink.CubicBezier {
        public CubicBezier(OliveLinkServer oliveLinkServer, UUID uuid, String str, float f, float f2, float f3, float f4, float f5, float f6, String str2) {
            super(oliveLinkServer, uuid, str, new Float[]{Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)}, Float.valueOf(f5), Float.valueOf(f6), null, "CurveEditor", str2);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public String getName() {
            return getName_();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public void registerChangeListener(Object obj, OliveLink.ValueChangeListener valueChangeListener) {
            doRegisterChangeListener(obj, valueChangeListener);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.CubicBezier
        public void set(float f, float f2, float f3, float f4) {
            throw new NotImplementedError("An operation is not implemented: Not yet implemented");
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.CubicBezier
        public float x1() {
            return internalGet(0).floatValue();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.CubicBezier
        public float x2() {
            return internalGet(1).floatValue();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.CubicBezier
        public float y1() {
            return internalGet(2).floatValue();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.CubicBezier
        public float y2() {
            return internalGet(3).floatValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FixedSizeVector<T extends Number> extends FixedSizeVectorBase<T> implements OliveLink.FixedSizeVector<T> {
        public FixedSizeVector(OliveLinkServer oliveLinkServer, UUID uuid, String str, T[] tArr, T t, T t2, T t3, String str2) {
            super(oliveLinkServer, uuid, str, tArr, t, t2, t3, NumericMeta.Companion.getType(Reflection.getOrCreateKotlinClass(tArr[0].getClass())), str2);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.FixedSizeVector
        public T get(int i) {
            return internalGet(i);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public String getName() {
            return getName_();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public void registerChangeListener(Object obj, OliveLink.ValueChangeListener valueChangeListener) {
            doRegisterChangeListener(obj, valueChangeListener);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.FixedSizeVector
        public void set(int i, T t) {
            getValueLock_().lock();
            try {
                Object[] objArr = (Object[]) getValue_();
                Number[] numberArr = (Number[]) Arrays.copyOf(objArr, objArr.length);
                if (i >= 0 && i < numberArr.length && !Intrinsics.areEqual(numberArr[i], t)) {
                    numberArr[i] = t;
                    internalSet(numberArr, true, "user");
                }
            } finally {
                getValueLock_().unlock();
            }
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.FixedSizeVector
        public int size() {
            return getLength_();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public class FixedSizeVectorBase<T extends Number> extends Base<T[]> {
        private final int length_;

        public FixedSizeVectorBase(OliveLinkServer oliveLinkServer, UUID uuid, String str, T[] tArr, T t, T t2, T t3, String str2, String str3) {
            super(oliveLinkServer, uuid, PropertyType.kNumeric, tArr.length, str, str3, NumericMeta.Companion.make(t, t2, t3, str2), tArr, Reflection.getOrCreateKotlinClass(tArr[0].getClass()));
            this.length_ = tArr.length;
            NativeLib.INSTANCE.require(tArr.length > 0, "initialValue must not be empty");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.innopeaktech.olivelink.server.OliveLinkProperty.Base
        public T[] fromNativeValue(double[] dArr, KClass kClass) {
            T[] tArr = (T[]) ((Number[]) Array.newInstance((Class<?>) JvmClassMappingKt.getJavaClass(kClass), dArr.length));
            int length = dArr.length;
            for (int i = 0; i < length; i++) {
                tArr[i] = NumericMeta.Companion.fromDouble(dArr[i], kClass);
            }
            return tArr;
        }

        public final int getLength_() {
            return this.length_;
        }

        public final T internalGet(int i) {
            getValueLock_().lock();
            try {
                return (T) ((Number[]) getValue_())[i];
            } finally {
                getValueLock_().unlock();
            }
        }

        @Override // com.innopeaktech.olivelink.server.OliveLinkProperty.Base
        public double[] toNativeValue(T[] tArr) {
            double[] dArr = new double[tArr.length];
            int length = tArr.length;
            for (int i = 0; i < length; i++) {
                dArr[i] = tArr[i].doubleValue();
            }
            return dArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PropertyType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PropertyType[] $VALUES;
        public static final PropertyType kNone = new PropertyType("kNone", 0);
        public static final PropertyType kNumeric = new PropertyType("kNumeric", 1);

        private static final /* synthetic */ PropertyType[] $values() {
            return new PropertyType[]{kNone, kNumeric};
        }

        static {
            PropertyType[] propertyTypeArr$values = $values();
            $VALUES = propertyTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(propertyTypeArr$values);
        }

        private PropertyType(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static PropertyType valueOf(String str) {
            return (PropertyType) Enum.valueOf(PropertyType.class, str);
        }

        public static PropertyType[] values() {
            return (PropertyType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Scalar<T extends Number> extends Base<T> implements OliveLink.Scalar<T> {
        public Scalar(OliveLinkServer oliveLinkServer, UUID uuid, String str, T t, T t2, T t3, T t4, String str2) {
            super(oliveLinkServer, uuid, PropertyType.kNumeric, 1, str, str2, NumericMeta.Companion.make$default(NumericMeta.Companion, t2, t3, t4, null, 8, null), t, Reflection.getOrCreateKotlinClass(t.getClass()));
        }

        @Override // com.innopeaktech.olivelink.server.OliveLinkProperty.Base
        public T fromNativeValue(double[] dArr, KClass kClass) {
            return (T) NumericMeta.Companion.fromDouble(dArr[0], kClass);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Scalar
        public T get() {
            getValueLock_().lock();
            try {
                return getValue_();
            } finally {
                getValueLock_().unlock();
            }
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public String getName() {
            return getName_();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public void registerChangeListener(Object obj, OliveLink.ValueChangeListener valueChangeListener) {
            doRegisterChangeListener(obj, valueChangeListener);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Scalar
        public void set(T t) {
            internalSet(t, true, "user");
        }

        @Override // com.innopeaktech.olivelink.server.OliveLinkProperty.Base
        public double[] toNativeValue(T t) {
            return new double[]{t.doubleValue()};
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NumericMeta {
        public static final Companion Companion = new Companion(null);
        private Double max_;
        private Double min_;
        private Double step_;
        private String type_ = "";
        private JSONObject json_ = new JSONObject();

        private final void refreshMetaString() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            Double d = this.min_;
            if (d != null) {
                jSONObject.put(ScreenBrightnessDisplayManagerRepository.TABLE_COLUMN_MIN, d);
            }
            Double d2 = this.max_;
            if (d2 != null) {
                jSONObject.put(ScreenBrightnessDisplayManagerRepository.TABLE_COLUMN_MAX, d2);
            }
            Double d3 = this.step_;
            if (d3 != null) {
                d3.getClass();
                if (d3.doubleValue() > 0.0d) {
                    jSONObject.put("step", this.step_);
                }
            }
            if (this.type_.length() != 0) {
                jSONObject.put("type", this.type_);
            }
            this.json_ = jSONObject;
        }

        public final NumericMeta reset() throws JSONException {
            this.min_ = null;
            this.max_ = null;
            this.step_ = null;
            this.type_ = "";
            refreshMetaString();
            return this;
        }

        public final NumericMeta setRange(Double d, Double d2, Double d3, String str) throws JSONException {
            if (d != null && d2 != null && d.doubleValue() > d2.doubleValue()) {
                NativeLib.INSTANCE.loge("Invalid range: min=" + d + ", max=" + d2);
                return this;
            }
            if (d3 != null && d3.doubleValue() <= 0.0d) {
                NativeLib.INSTANCE.loge("Step must be null or positive value: current value = " + d3);
                return this;
            }
            this.min_ = d;
            this.max_ = d2;
            this.step_ = d3;
            this.type_ = str;
            refreshMetaString();
            return this;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ JSONObject make$default(Companion companion, Number number, Number number2, Number number3, String str, int i, Object obj) {
                if ((i & 8) != 0) {
                    str = "";
                }
                return companion.make(number, number2, number3, str);
            }

            public final <T extends Number> T fromDouble(double d, KClass kClass) {
                if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                    return Float.valueOf((float) d);
                }
                if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    return Double.valueOf(d);
                }
                if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                    return Integer.valueOf((int) d);
                }
                if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    return Long.valueOf((long) d);
                }
                if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                    return Short.valueOf((short) d);
                }
                if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                    return Byte.valueOf((byte) d);
                }
                Path$$ExternalSyntheticBUOutline0.m("Unsupported number type");
                return null;
            }

            public final <T extends Number> String getType(KClass kClass) {
                return Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Integer.TYPE)) ? "Integer" : "Number";
            }

            public final <T extends Number> JSONObject make(T t, T t2, T t3, String str) {
                return new NumericMeta().setRange(t == null ? null : Double.valueOf(t.doubleValue()), t2 == null ? null : Double.valueOf(t2.doubleValue()), t3 != null ? Double.valueOf(t3.doubleValue()) : null, str).json_;
            }

            private Companion() {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Selector<T extends Enum<T>> extends Base<T> implements OliveLink.Selector<T> {
        public static final Companion Companion = new Companion(null);

        public Selector(OliveLinkServer oliveLinkServer, UUID uuid, String str, T t, String str2) {
            super(oliveLinkServer, uuid, PropertyType.kNumeric, 1, str, str2, Companion.genEnumMeta(t.getClass()), t, Reflection.getOrCreateKotlinClass(t.getClass()));
        }

        @Override // com.innopeaktech.olivelink.server.OliveLinkProperty.Base
        public T fromNativeValue(double[] dArr, KClass kClass) {
            int i = (int) dArr[0];
            Object[] enumConstants = JvmClassMappingKt.getJavaClass(kClass).getEnumConstants();
            if (i >= 0 && i < enumConstants.length) {
                return (T) enumConstants[i];
            }
            NativeLib.INSTANCE.loge("Enum value out of range: " + i + ". Fallback to the first value.");
            return (T) enumConstants[0];
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Selector
        public T get() {
            return internalGet();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public String getName() {
            return getName_();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public void registerChangeListener(Object obj, OliveLink.ValueChangeListener valueChangeListener) {
            doRegisterChangeListener(obj, valueChangeListener);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Selector
        public void set(T t) {
            internalSet(t, true, "user");
        }

        @Override // com.innopeaktech.olivelink.server.OliveLinkProperty.Base
        public double[] toNativeValue(T t) {
            Enum[] enumArr = (Enum[]) t.getClass().getEnumConstants();
            enumArr.getClass();
            int length = enumArr.length;
            for (int i = 0; i < length; i++) {
                if (Intrinsics.areEqual(enumArr[i], t)) {
                    return new double[]{i};
                }
            }
            return new double[]{0.0d};
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final JSONObject genEnumMeta(Class<?> cls) throws JSONException {
                Object[] enumConstants = cls.getEnumConstants();
                JSONObject jSONObject = new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "Enum")));
                for (Object obj : enumConstants) {
                    jSONObject.accumulate("values", obj);
                }
                return jSONObject;
            }

            private Companion() {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Condition extends Base<Boolean> implements OliveLink.Condition {
        public Condition(OliveLinkServer oliveLinkServer, UUID uuid, String str, boolean z, String str2) {
            super(oliveLinkServer, uuid, PropertyType.kNumeric, 1, str, str2, new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "Boolean"))), Boolean.valueOf(z), Reflection.getOrCreateKotlinClass(Boolean.TYPE));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.innopeaktech.olivelink.server.OliveLinkProperty.Base
        public Boolean fromNativeValue(double[] dArr, KClass kClass) {
            return Boolean.valueOf(!(dArr[0] == 0.0d));
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Condition
        public boolean get() {
            return internalGet().booleanValue();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public String getName() {
            return getName_();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public void registerChangeListener(Object obj, OliveLink.ValueChangeListener valueChangeListener) {
            doRegisterChangeListener(obj, valueChangeListener);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Condition
        public void set(boolean z) {
            internalSet(Boolean.valueOf(z), true, "user");
        }

        public double[] toNativeValue(boolean z) {
            return new double[]{z ? 1.0d : 0.0d};
        }

        @Override // com.innopeaktech.olivelink.server.OliveLinkProperty.Base
        public /* bridge */ /* synthetic */ double[] toNativeValue(Boolean bool) {
            return toNativeValue(bool.booleanValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class OliveLinkColor extends FixedSizeVectorBase<Float> implements OliveLink.Color {
        public OliveLinkColor(OliveLinkServer oliveLinkServer, UUID uuid, String str, float f, float f2, float f3, float f4, String str2) {
            super(oliveLinkServer, uuid, str, new Float[]{Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)}, null, null, null, "Color", str2);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Color
        public float a() {
            return internalGet(3).floatValue();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Color
        public float b() {
            return internalGet(2).floatValue();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Color
        public float g() {
            return internalGet(1).floatValue();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public String getName() {
            return getName_();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Color
        public float r() {
            return internalGet(0).floatValue();
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Property
        public void registerChangeListener(Object obj, OliveLink.ValueChangeListener valueChangeListener) {
            doRegisterChangeListener(obj, valueChangeListener);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Color
        public void set(Color color) {
            internalSet(new Float[]{Float.valueOf(color.red()), Float.valueOf(color.green()), Float.valueOf(color.blue()), Float.valueOf(color.alpha())}, true, "user");
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Color
        public Color toAndroidColor() {
            return Color.valueOf(r(), g(), b(), a());
        }

        public /* synthetic */ OliveLinkColor(OliveLinkServer oliveLinkServer, UUID uuid, String str, float f, float f2, float f3, float f4, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(oliveLinkServer, uuid, str, f, f2, f3, f4, (i & 128) != 0 ? "" : str2);
        }

        public OliveLinkColor(OliveLinkServer oliveLinkServer, UUID uuid, String str, float f, float f2, float f3, float f4) {
            this(oliveLinkServer, uuid, str, f, f2, f3, f4, null, 128, null);
        }

        @Override // com.innopeaktech.olivelink.server.OliveLink.Color
        public void set(float f, float f2, float f3, float f4) {
            internalSet(new Float[]{Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)}, true, "user");
        }
    }
}

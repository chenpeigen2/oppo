package com.google.gson;

import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialCursorHelper$parseRowData$instanceCreator$1;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class GsonBuilder {
    public Excluder excluder = Excluder.DEFAULT;
    public LongSerializationPolicy longSerializationPolicy = LongSerializationPolicy.DEFAULT;
    public FieldNamingStrategy fieldNamingPolicy = FieldNamingPolicy.IDENTITY;
    public final Map instanceCreators = new HashMap();
    public final List factories = new ArrayList();
    public final List hierarchyFactories = new ArrayList();
    public String datePattern = null;
    public int dateStyle = 2;
    public final int timeStyle = 2;
    public boolean escapeHtmlChars = true;
    public final boolean useJdkUnsafe = true;
    public ToNumberStrategy objectToNumberStrategy = ToNumberPolicy.DOUBLE;
    public ToNumberStrategy numberToNumberStrategy = ToNumberPolicy.LAZILY_PARSED_NUMBER;
    public final LinkedList reflectionFilters = new LinkedList();

    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.Gson create() {
        /*
            r14 = this;
            java.util.ArrayList r9 = new java.util.ArrayList
            java.util.List r0 = r14.factories
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            java.util.List r1 = r14.hierarchyFactories
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r1 = r1.size()
            int r1 = r1 + r0
            int r1 = r1 + 3
            r9.<init>(r1)
            java.util.List r0 = r14.factories
            r9.addAll(r0)
            java.util.Collections.reverse(r9)
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r1 = r14.hierarchyFactories
            r0.<init>(r1)
            java.util.Collections.reverse(r0)
            r9.addAll(r0)
            java.lang.String r0 = r14.datePattern
            int r1 = r14.dateStyle
            boolean r2 = com.google.gson.internal.sql.SqlTypesSupport.SUPPORTS_SQL_TYPES
            r3 = 0
            if (r0 == 0) goto L57
            java.lang.String r4 = r0.trim()
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L57
            com.google.gson.internal.bind.DefaultDateTypeAdapter$DateType$1 r1 = com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType.DATE
            com.google.gson.TypeAdapterFactory r1 = r1.createAdapterFactory(r0)
            if (r2 == 0) goto L55
            com.google.gson.internal.sql.SqlTypesSupport$1 r3 = com.google.gson.internal.sql.SqlTypesSupport.TIMESTAMP_DATE_TYPE
            com.google.gson.TypeAdapterFactory r3 = r3.createAdapterFactory(r0)
            com.google.gson.internal.sql.SqlTypesSupport$1 r4 = com.google.gson.internal.sql.SqlTypesSupport.DATE_DATE_TYPE
            com.google.gson.TypeAdapterFactory r0 = r4.createAdapterFactory(r0)
            goto L78
        L55:
            r0 = r3
            goto L78
        L57:
            r0 = 2
            if (r1 == r0) goto L83
            int r4 = r14.timeStyle
            if (r4 == r0) goto L83
            com.google.gson.internal.bind.DefaultDateTypeAdapter$DateType$1 r0 = com.google.gson.internal.bind.DefaultDateTypeAdapter.DateType.DATE
            com.google.gson.TypeAdapterFactory r0 = r0.createAdapterFactory(r1, r4)
            if (r2 == 0) goto L76
            com.google.gson.internal.sql.SqlTypesSupport$1 r3 = com.google.gson.internal.sql.SqlTypesSupport.TIMESTAMP_DATE_TYPE
            com.google.gson.TypeAdapterFactory r3 = r3.createAdapterFactory(r1, r4)
            com.google.gson.internal.sql.SqlTypesSupport$1 r5 = com.google.gson.internal.sql.SqlTypesSupport.DATE_DATE_TYPE
            com.google.gson.TypeAdapterFactory r1 = r5.createAdapterFactory(r1, r4)
            r13 = r1
            r1 = r0
            r0 = r13
            goto L78
        L76:
            r1 = r0
            goto L55
        L78:
            r9.add(r1)
            if (r2 == 0) goto L83
            r9.add(r3)
            r9.add(r0)
        L83:
            com.google.gson.Gson r0 = new com.google.gson.Gson
            com.google.gson.internal.Excluder r1 = r14.excluder
            com.google.gson.FieldNamingStrategy r2 = r14.fieldNamingPolicy
            java.util.HashMap r3 = new java.util.HashMap
            java.util.Map r4 = r14.instanceCreators
            r3.<init>(r4)
            boolean r4 = r14.escapeHtmlChars
            com.google.gson.LongSerializationPolicy r6 = r14.longSerializationPolicy
            java.util.ArrayList r7 = new java.util.ArrayList
            java.util.List r5 = r14.factories
            r7.<init>(r5)
            java.util.ArrayList r8 = new java.util.ArrayList
            java.util.List r5 = r14.hierarchyFactories
            r8.<init>(r5)
            com.google.gson.ToNumberStrategy r10 = r14.objectToNumberStrategy
            com.google.gson.ToNumberStrategy r11 = r14.numberToNumberStrategy
            java.util.ArrayList r12 = new java.util.ArrayList
            java.util.LinkedList r5 = r14.reflectionFilters
            r12.<init>(r5)
            boolean r5 = r14.useJdkUnsafe
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.GsonBuilder.create():com.google.gson.Gson");
    }

    public final void registerTypeAdapter(Object obj, Type type) {
        boolean z = obj instanceof OplusPictorialCursorHelper$parseRowData$instanceCreator$1;
        C$Gson$Preconditions.checkArgument(z || (obj instanceof TypeAdapter));
        if (z) {
            this.instanceCreators.put(type, (OplusPictorialCursorHelper$parseRowData$instanceCreator$1) obj);
        }
        if (obj instanceof TypeAdapter) {
            this.factories.add(TypeAdapters.newFactory(new TypeToken(type), (TypeAdapter) obj));
        }
    }

    public GsonBuilder setDateFormat(int i) {
        this.dateStyle = i;
        this.datePattern = null;
        return this;
    }

    public GsonBuilder setExclusionStrategies(ExclusionStrategy... exclusionStrategyArr) {
        Objects.requireNonNull(exclusionStrategyArr);
        for (ExclusionStrategy exclusionStrategy : exclusionStrategyArr) {
            Excluder excluder = this.excluder;
            Excluder excluderClone = excluder.m8968clone();
            ArrayList arrayList = new ArrayList(excluder.serializationStrategies);
            excluderClone.serializationStrategies = arrayList;
            arrayList.add(exclusionStrategy);
            ArrayList arrayList2 = new ArrayList(excluder.deserializationStrategies);
            excluderClone.deserializationStrategies = arrayList2;
            arrayList2.add(exclusionStrategy);
            this.excluder = excluderClone;
        }
        return this;
    }

    public GsonBuilder setFieldNamingPolicy(FieldNamingPolicy fieldNamingPolicy) {
        return setFieldNamingStrategy(fieldNamingPolicy);
    }

    public GsonBuilder setFieldNamingStrategy(FieldNamingStrategy fieldNamingStrategy) {
        Objects.requireNonNull(fieldNamingStrategy);
        this.fieldNamingPolicy = fieldNamingStrategy;
        return this;
    }

    public GsonBuilder setLongSerializationPolicy(LongSerializationPolicy longSerializationPolicy) {
        Objects.requireNonNull(longSerializationPolicy);
        this.longSerializationPolicy = longSerializationPolicy;
        return this;
    }

    public GsonBuilder setNumberToNumberStrategy(ToNumberStrategy toNumberStrategy) {
        Objects.requireNonNull(toNumberStrategy);
        this.numberToNumberStrategy = toNumberStrategy;
        return this;
    }

    public GsonBuilder setObjectToNumberStrategy(ToNumberStrategy toNumberStrategy) {
        Objects.requireNonNull(toNumberStrategy);
        this.objectToNumberStrategy = toNumberStrategy;
        return this;
    }

    public GsonBuilder setVersion(double d) {
        if (Double.isNaN(d) || d < 0.0d) {
            Gson$$ExternalSyntheticBUOutline0.m("Invalid version: ", d);
            return null;
        }
        Excluder excluderClone = this.excluder.m8968clone();
        excluderClone.version = d;
        this.excluder = excluderClone;
        return this;
    }

    public GsonBuilder setDateFormat(String str) {
        this.datePattern = str;
        return this;
    }
}

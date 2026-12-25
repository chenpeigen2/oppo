package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ServiceDescriptor {
    public final Collection methods;
    public final String name;
    public final Object schemaDescriptor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public List methods;
        public String name;
        public Object schemaDescriptor;

        public final void addMethod(MethodDescriptor methodDescriptor) {
            List list = this.methods;
            methodDescriptor.getClass();
            list.add(methodDescriptor);
        }

        public Builder setName(String str) {
            str.getClass();
            this.name = str;
            return this;
        }

        public Builder setSchemaDescriptor(Object obj) {
            this.schemaDescriptor = obj;
            return this;
        }
    }

    public ServiceDescriptor(Builder builder) {
        String str = builder.name;
        this.name = str;
        ArrayList arrayList = (ArrayList) builder.methods;
        HashSet hashSet = new HashSet(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            MethodDescriptor methodDescriptor = (MethodDescriptor) obj;
            methodDescriptor.getClass();
            String serviceName = methodDescriptor.getServiceName();
            Preconditions.checkArgument(str.equals(serviceName), "service names %s != %s", serviceName, str);
            Preconditions.checkArgument(methodDescriptor.getFullMethodName(), hashSet.add(methodDescriptor.getFullMethodName()), "duplicate name %s");
        }
        this.methods = Collections.unmodifiableList(new ArrayList(builder.methods));
        this.schemaDescriptor = builder.schemaDescriptor;
    }

    public Collection<MethodDescriptor> getMethods() {
        return this.methods;
    }

    public String getName() {
        return this.name;
    }

    public Object getSchemaDescriptor() {
        return this.schemaDescriptor;
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(this.name, EarphoneController.COLUMN_NAME);
        stringHelper.add(this.schemaDescriptor, "schemaDescriptor");
        stringHelper.add(this.methods, "methods");
        stringHelper.omitNullValues = true;
        return stringHelper.toString();
    }
}

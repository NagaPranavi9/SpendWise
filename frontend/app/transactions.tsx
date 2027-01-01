import React, { useMemo, useState } from "react";
import { View, Text, ScrollView, TextInput, Pressable } from "react-native";
import { Ionicons } from "@expo/vector-icons";
import { Page, Content, Heading, Card, Label } from "./components";
import { colors } from "./theme";
const rows = [
  { name: "Swiggy", category: "Food & Dining", date: "01 Jan 2027", amount: 425, type: "DEBIT", icon: "fast-food-outline" as const },
  { name: "Salary", category: "Income", date: "01 Jan 2027", amount: 85000, type: "CREDIT", icon: "wallet-outline" as const },
  { name: "Uber", category: "Transport", date: "31 Dec 2026", amount: 189, type: "DEBIT", icon: "car-outline" as const },
  { name: "DMart", category: "Groceries", date: "30 Dec 2026", amount: 1649, type: "DEBIT", icon: "cart-outline" as const },
  { name: "Netflix", category: "Entertainment", date: "28 Dec 2026", amount: 649, type: "DEBIT", icon: "play-circle-outline" as const },
];
export default function TransactionsScreen() {
 const [filter,setFilter] = useState("ALL"); const [search,setSearch] = useState("");
 const data = useMemo(()=>rows.filter(r=>(filter==="ALL"||r.type===filter)&&`${r.name} ${r.category}`.toLowerCase().includes(search.toLowerCase())),[filter,search]);
 return <Page><ScrollView showsVerticalScrollIndicator={false}><Content>
  <Heading title="Activity" subtitle="Your transactions, all in one place." />
  <Card>
   <Text style={{ color: colors.text, fontWeight:"700", fontSize:12, marginBottom:9 }}>Search transactions</Text>
   <View style={{ flexDirection:"row", alignItems:"center", backgroundColor:"#F7F9FC", borderWidth:1, borderColor:colors.border, borderRadius:12, paddingHorizontal:12, marginBottom:14 }}><Ionicons name="search" size={17} color={colors.muted}/><TextInput value={search} onChangeText={setSearch} placeholder="Search merchant or category" placeholderTextColor="#9AA6B5" style={{ flex:1, height:44, paddingHorizontal:9, color:colors.text, outlineStyle:"none" as any }}/></View>
   <View style={{ flexDirection:"row", gap:8, marginBottom:10 }}>{["ALL","DEBIT","CREDIT"].map(f=><Pressable key={f} onPress={()=>setFilter(f)} style={{ backgroundColor:filter===f?colors.navy:"#F0F3F7", borderRadius:20, paddingHorizontal:15, paddingVertical:9 }}><Text style={{ color:filter===f?"#FFFFFF":colors.muted, fontSize:11, fontWeight:"800" }}>{f}</Text></Pressable>)}</View>
   {data.map((r,i)=><View key={r.name} style={{ flexDirection:"row", alignItems:"center", paddingVertical:15, borderTopWidth:i===0?0:1, borderTopColor:colors.border, gap:12 }}>
    <View style={{ width:40,height:40,borderRadius:13,backgroundColor:r.type==="CREDIT"?"#E8F8F1":"#EDF3FA",alignItems:"center",justifyContent:"center" }}><Ionicons name={r.icon} size={19} color={r.type==="CREDIT"?colors.green:colors.navy}/></View>
    <View style={{ flex:1 }}><Text style={{ color:colors.text,fontWeight:"800",fontSize:13 }}>{r.name}</Text><Text style={{ color:colors.muted,fontSize:11,marginTop:3 }}>{r.category} · {r.date}</Text></View>
    <Text style={{ color:r.type==="CREDIT"?colors.green:colors.text,fontWeight:"800",fontSize:13 }}>{r.type==="CREDIT"?"+":"−"}₹{r.amount.toLocaleString("en-IN")}</Text>
   </View>)}
   {data.length===0&&<Text style={{ color:colors.muted,textAlign:"center",padding:28 }}>No transactions match your search.</Text>}
  </Card>
  <Text style={{ color:colors.muted,fontSize:10,textAlign:"center",marginTop:18 }}>Sample transaction data · Portfolio demonstration</Text>
 </Content></ScrollView></Page>;
}

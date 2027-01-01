import React from "react";
import { View, Text, ScrollView } from "react-native";
import { Ionicons } from "@expo/vector-icons";
import { Page, Content, Heading, Card, SectionTitle, Label, Amount } from "./components";
import { colors } from "./theme";
const categories = [{name:"Groceries",amount:"₹1,649",pct:57,color:"#6B8DB7"},{name:"Entertainment",amount:"₹649",pct:22,color:"#A38AD1"},{name:"Food & Dining",amount:"₹425",pct:15,color:colors.teal},{name:"Transport",amount:"₹189",pct:6,color:"#E6A45C"}];
export default function AnalyticsScreen(){return <Page><ScrollView showsVerticalScrollIndicator={false}><Content>
 <Heading title="Insights" subtitle="Understand where your money goes and build better habits."/>
 <View style={{flexDirection:"row",flexWrap:"wrap",gap:13,marginBottom:16}}>
  <Card style={{flex:1,minWidth:180}}><Label>Total income</Label><Amount positive large>₹85,000</Amount><Text style={{color:colors.muted,fontSize:11,marginTop:7}}>January 2027</Text></Card>
  <Card style={{flex:1,minWidth:180}}><Label>Total expenses</Label><Amount large>₹2,912</Amount><Text style={{color:colors.muted,fontSize:11,marginTop:7}}>January 2027</Text></Card>
  <Card style={{flex:1,minWidth:180}}><Label>Savings rate</Label><Amount large>96.6%</Amount><Text style={{color:colors.muted,fontSize:11,marginTop:7}}>Based on demo figures</Text></Card>
 </View>
 <Card><SectionTitle title="Expense breakdown" action="January 2027"/>{categories.map(c=><View key={c.name} style={{marginTop:15}}><View style={{flexDirection:"row",justifyContent:"space-between",marginBottom:8}}><Text style={{color:colors.text,fontWeight:"700",fontSize:12}}>{c.name}</Text><Text style={{color:colors.text,fontWeight:"800",fontSize:12}}>{c.amount}</Text></View><View style={{height:8,backgroundColor:"#EEF2F6",borderRadius:8,overflow:"hidden"}}><View style={{width:`${c.pct}%`,height:8,backgroundColor:c.color,borderRadius:8}}/></View></View>)}</Card>
 <Card style={{marginTop:15}}><SectionTitle title="Monthly snapshot"/><View style={{flexDirection:"row",alignItems:"center",gap:12}}><View style={{width:44,height:44,borderRadius:14,backgroundColor:"#E8F8F1",alignItems:"center",justifyContent:"center"}}><Ionicons name="trending-up" size={21} color={colors.green}/></View><View style={{flex:1}}><Text style={{color:colors.text,fontWeight:"800",fontSize:13}}>You're spending below your income</Text><Text style={{color:colors.muted,fontSize:11,marginTop:4}}>Your sample income is higher than recorded expenses this month.</Text></View></View></Card>
 <Text style={{color:colors.muted,fontSize:10,textAlign:"center",marginTop:18}}>Insights are calculated from sample portfolio data.</Text>
 </Content></ScrollView></Page>}

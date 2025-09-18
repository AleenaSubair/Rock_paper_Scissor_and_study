console.log('hi');
let name = 'neehara';//variable declaration with lwt keyword
console.log(name);//it is un defined without assign any value
//variable name shouldn't be a reserved keyword like 'let',if etc
//they should be meaningfull
//can't be start with number
//can't contain space or hyphen
//when declare a varible like first name as per camel notation the first letters f&n must be capital
//case sensitive
  let a = 'alo',
   b = 'alli';
   console.log(a,b);
   let name2 = 'ambika';// String Literal
   let age = 28;//Number Literal
   let isApproved = true;//Boolean Literal
   let firstname = undefined; // can also exclusivly set undefined
   let lastName = null;// use null when wnat to explicitly clear a variable
   let person ={
    name: 'sugu',
    age: 21
   }; // person is a object .braces are called object literals and thigs b/w braces are keyvalue pairs
   console.log(person);

   //dot notation :to change persons keyvalue

   person.name ='maya';

   //bracket notation: to change a property or keyvalue member

   person['name'] = 'nora'

   //arrays

   let selectedcolor = ['red','blue'];//square brackets are array literals.brackets without anything is empty array 
   console.log(selectedcolor);
   // to display array element with reference of index

   console.log(selectedcolor[0]);

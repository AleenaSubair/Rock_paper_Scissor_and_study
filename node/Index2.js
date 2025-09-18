var http = require('http');
http.createServer(function(tataa,biebie){
    biebie.writeHead(200,{'Content-Type':'text/html'});
    biebie.end('<b>blaaaaaa</b>');

}).listen(8080);
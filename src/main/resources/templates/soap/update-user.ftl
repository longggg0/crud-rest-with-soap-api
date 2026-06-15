<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:usr="http://example.com/users">
    <soapenv:Header/>
    <soapenv:Body>
        <usr:UpdateUserRequest>
            <usr:id>${id}</usr:id>
            <usr:name>${name}</usr:name>
            <usr:age>${age}</usr:age>
            <usr:email>${email}</usr:email>
            <usr:position>${position}</usr:position>
        </usr:UpdateUserRequest>
    </soapenv:Body>
</soapenv:Envelope>